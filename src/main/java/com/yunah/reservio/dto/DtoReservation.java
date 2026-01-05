package com.yunah.reservio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoReservation {

    private Integer id;

    private String title;

    private Integer meetingRoomId;

    private LocalDateTime startingTime;

    private LocalDateTime endingTime;

}
