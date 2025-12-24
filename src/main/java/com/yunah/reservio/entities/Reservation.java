package com.yunah.reservio.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="reservation")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reservation implements Comparable<Reservation>{

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="title")
    private String title;

    @Column(name="meeting_room_id")
    private Integer meetingRoomId;

    @Column(name="starting_time")
    private LocalDateTime startingTime;

    @Column(name="ending_time")
    private LocalDateTime endingTime;

    @ManyToOne
    @JoinColumn(name="user_id",nullable = false)
    private User user;

    @Override
    public int compareTo(Reservation other) {

        if (this.startingTime == null || other.startingTime == null) {
            return 0;
        }

        return this.startingTime.compareTo(other.startingTime);
    }
}
