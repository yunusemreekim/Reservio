package com.yunah.reservio.controller;

import com.yunah.reservio.dto.DtoReservation;
import com.yunah.reservio.dto.DtoReservationIU;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface IReservationController {
    public DtoReservation saveReservation(DtoReservationIU dtoReservationIU);

    public List<DtoReservation> getReservations();

    public DtoReservation getOneReservation(Integer id);

    public void deleteReservation(Integer id);

    public DtoReservation updateReservation(DtoReservationIU dtoReservationIU,Integer id);

    // Controller'a yeni endpoint ekle
    @GetMapping(path = "/user/{userId}")
    List<DtoReservation> getReservationsByUserId(@PathVariable(name = "userId") Integer userId);
}
