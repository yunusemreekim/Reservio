package com.yunah.reservio.service;

import com.yunah.reservio.dto.DtoReservation;
import com.yunah.reservio.dto.DtoReservationIU;

import java.util.List;

public interface IReservationService {

    public DtoReservation saveReservation(DtoReservationIU dtoReservationIU);

    public List<DtoReservation> getReservationsByUserId(Integer userId);

    public List<DtoReservation> getReservations();

    public DtoReservation getOneReservation(Integer id);

    public void deleteReservation(Integer id);

    public DtoReservation updateReservation(DtoReservationIU dtoReservationIU,Integer id);

}
