package com.yunah.reservio.controller.impl;

import com.yunah.reservio.controller.IReservationController;
import com.yunah.reservio.dto.DtoReservation;
import com.yunah.reservio.dto.DtoReservationIU;
import com.yunah.reservio.service.impl.ReservationServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/rest/api/reservation")
public class ReservationControllerImpl implements IReservationController {

    @Autowired
    private ReservationServiceImpl reservationService;

    @PostMapping(path="/save")
    @Override
    public DtoReservation saveReservation(@RequestBody @Valid DtoReservationIU dtoReservationIU) {
        return reservationService.saveReservation(dtoReservationIU);
    }

    @GetMapping(path="/get")
    @Override
    public List<DtoReservation> getReservations() {
        return reservationService.getReservations();
    }

    @GetMapping(path="/get/{id}")
    @Override
    public DtoReservation getOneReservation(@PathVariable(name="id") Integer id) {
        return reservationService.getOneReservation(id);
    }

    @DeleteMapping(path="/delete/{id}")
    @Override
    public void deleteReservation(@PathVariable(name="id") Integer id) {
        reservationService.deleteReservation(id);
    }

    @PutMapping(path="/update/{id}")
    @Override
    public DtoReservation updateReservation(@RequestBody @Valid DtoReservationIU dtoReservationIU,@PathVariable(name="id") Integer id) {
        return reservationService.updateReservation(dtoReservationIU, id);
    }

    @GetMapping(path = "/user/{userId}")
    @Override
    public List<DtoReservation> getReservationsByUserId(@PathVariable(name = "userId") Integer userId) {
        return reservationService.getReservationsByUserId(userId);
    }
}
