package com.yunah.reservio.service.impl;

import com.yunah.reservio.datastructures.heap.ReservationMinHeap;
import com.yunah.reservio.datastructures.tree.DateInterval;
import com.yunah.reservio.datastructures.tree.ReservationIntervalTree;
import com.yunah.reservio.dto.DtoReservation;
import com.yunah.reservio.dto.DtoReservationIU;
import com.yunah.reservio.entities.Reservation;
import com.yunah.reservio.entities.User;
import com.yunah.reservio.repository.ReservationRepository;
import com.yunah.reservio.repository.UserRepository;
import com.yunah.reservio.service.IReservationService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ReservationServiceImpl implements IReservationService {

    @Autowired
    private UserRepository userRepository;
    private ReservationRepository reservationRepository;

    private final Map<Integer,ReservationIntervalTree> intervalTree;
    private final Map<Integer,ReservationMinHeap> minHeap;

    @Autowired
    public ReservationServiceImpl(ReservationRepository reservationRepository){
        this.intervalTree=new HashMap<>();
        this.minHeap=new HashMap<>();
        this.reservationRepository=reservationRepository;

            initializeSalonStructures(1);
            initializeSalonStructures(2);
            initializeSalonStructures(3);
    }
    private void initializeSalonStructures(int meetingRoomId) {
        intervalTree.put(meetingRoomId, new ReservationIntervalTree());
        minHeap.put(meetingRoomId, new ReservationMinHeap());
    }

    @PostConstruct
    public void loadDataStructures(){
        List<Reservation> allReservations=reservationRepository.findAll();
        for(Reservation res:allReservations){

            int meetingRoomId=res.getMeetingRoomId();

            if(intervalTree.containsKey(meetingRoomId)){
                intervalTree.get(meetingRoomId).insert(res.getStartingTime(),res.getEndingTime(),res.getId());
            }
        }
        System.out.println("Data structures synchronized for 3 meeting rooms");
    }
    @Override
    public DtoReservation saveReservation(DtoReservationIU dtoReservationIU) {
        Integer targetMeetingRoomId=dtoReservationIU.getMeetingRoomId();

        User user = userRepository.findById(dtoReservationIU.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found. ID: " + dtoReservationIU.getUserId()));

        if(!intervalTree.containsKey(targetMeetingRoomId)){
            throw new RuntimeException("Invalid Salon ID! Only salons 1, 2, and 3 are available.");
        }

        ReservationIntervalTree targetTree=intervalTree.get(targetMeetingRoomId);

        DateInterval overlap=targetTree.findOverlappingInterval(
          dtoReservationIU.getStartingTime(),
          dtoReservationIU.getEndingTime()
        );

        if(overlap!=null){
            throw new RuntimeException("Meeting room "+targetMeetingRoomId+" is already booked for this tine slot! Conflicting Reservation ID: "+overlap.getReservationId());
        }
        Reservation reservation=new Reservation();
        BeanUtils.copyProperties(dtoReservationIU,reservation);
        reservation.setUser(user);
        Reservation savedReservation=reservationRepository.save(reservation);

        targetTree.insert(savedReservation.getStartingTime(),savedReservation.getEndingTime(),savedReservation.getId());
        minHeap.get(targetMeetingRoomId).insert(savedReservation);

        DtoReservation response=new DtoReservation();
        BeanUtils.copyProperties(savedReservation,response);

        return response;
    }

    @Override
    public List<DtoReservation> getReservationsByUserId(Integer userId) {
        List<Reservation> reservations = reservationRepository.findByUserId(userId);
        List<DtoReservation> dtoReservations = new ArrayList<>();

        for (Reservation res : reservations) {
            DtoReservation dto = new DtoReservation();
            BeanUtils.copyProperties(res, dto);
            dto.setId(res.getId());
            dtoReservations.add(dto);
        }
        return dtoReservations;
    }


    @Override
    public List<DtoReservation> getReservations() {

        return reservationRepository.findAll().stream().map(res -> {
            DtoReservation dto = new DtoReservation();
            BeanUtils.copyProperties(res, dto);
            return dto;
        }).toList();

    }

    @Override
    public DtoReservation getOneReservation(Integer id) {
        DtoReservation response=new DtoReservation();
        Optional<Reservation> optional=reservationRepository.findById(id);
        if(optional.isPresent()){
            Reservation dbReservation = optional.get();
            BeanUtils.copyProperties(dbReservation,response);
            return response;
        }else{
            return null;
        }
    }

    @Override
    public void deleteReservation(Integer id) {
        Reservation reservation=reservationRepository.findById(id).orElseThrow(()-> new RuntimeException("Reservation not found"));

        reservationRepository.deleteById(id);

        ReservationIntervalTree tree=intervalTree.get(reservation.getMeetingRoomId());
        if(tree!=null){
            tree.delete(id,reservation.getStartingTime());
        }
    }

    @Override
    public DtoReservation updateReservation(DtoReservationIU dtoReservationIU, Integer id) {
        Reservation existingRes = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found!"));

        int oldRoomId = existingRes.getMeetingRoomId();
        int newRoomId = dtoReservationIU.getMeetingRoomId();

        ReservationIntervalTree newTree = intervalTree.get(newRoomId);
        DateInterval overlap = newTree.findOverlappingInterval(dtoReservationIU.getStartingTime(), dtoReservationIU.getEndingTime());

        if (overlap != null && !overlap.getReservationId().equals(id)) {
            throw new RuntimeException("Slot is already booked by reservation: " + overlap.getReservationId());
        }

        intervalTree.get(oldRoomId).delete(id, existingRes.getStartingTime());

        BeanUtils.copyProperties(dtoReservationIU, existingRes);
        Reservation updatedRes = reservationRepository.save(existingRes);

        newTree.insert(updatedRes.getStartingTime(), updatedRes.getEndingTime(), updatedRes.getId());

        DtoReservation response = new DtoReservation();
        BeanUtils.copyProperties(updatedRes, response);
        return response;
    }
}