package com.yunah.reservio.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoReservationIU {

    @NotBlank(message = "Title is required.")
    private String title;

    @NotBlank(message = "Meeting Room ID is required.")
    private Integer meetingRoomId;

    @NotBlank(message = "Starting Time is required.")
    private LocalDateTime startingTime;

    @NotBlank(message = "Ending Time is required")
    private LocalDateTime endingTime;

}