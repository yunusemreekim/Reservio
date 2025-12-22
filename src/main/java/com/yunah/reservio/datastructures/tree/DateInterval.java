package com.yunah.reservio.datastructures.tree;

import lombok.Data;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Data
public class DateInterval {
    private LocalDateTime start;

    private LocalDateTime end;

    private Integer reservationId;

    public DateInterval(LocalDateTime start,LocalDateTime end,Integer reservationId){
        if(start.isAfter(end)||start.isEqual(end)){
            throw new IllegalArgumentException("Start time must be before end time.");
        }
        this.start=start;
        this.end=end;
        this.reservationId=reservationId;
    }

    public boolean overlaps(LocalDateTime otherStart,LocalDateTime otherEnd){
        return this.start.isBefore(otherEnd)&&otherStart.isBefore(this.end);
    }

    public LocalDateTime getEnd() {
        return end;
    }
}
