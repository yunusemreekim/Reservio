package com.yunah.reservio.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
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

    private Integer id;

    private String title;

    @NotNull(message = "Meeting Room ID is required.")
    private Integer meetingRoomId;

    @NotNull(message = "Starting Time is required.")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss",shape = JsonFormat.Shape.STRING)
    private LocalDateTime startingTime;

    @NotNull(message = "Ending Time is required")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss",shape = JsonFormat.Shape.STRING)
    private LocalDateTime endingTime;

    @NotNull
    private Integer userId;

}