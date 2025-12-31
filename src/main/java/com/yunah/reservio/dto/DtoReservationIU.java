package com.yunah.reservio.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

    @NotNull(message = "Meeting Room ID is required.")
    private Integer meetingRoomId;

    @NotNull(message = "Starting Time is required.")
    private LocalDateTime startingTime;

    @NotNull(message = "Ending Time is required")
    private LocalDateTime endingTime;

    @NotNull
    private Integer userId;

}