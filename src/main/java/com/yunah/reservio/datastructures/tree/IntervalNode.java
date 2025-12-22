package com.yunah.reservio.datastructures.tree;

import java.time.LocalDateTime;

public class IntervalNode {
    DateInterval interval;
    LocalDateTime maxEnd;
    IntervalNode left;
    IntervalNode right;

    public IntervalNode(DateInterval interval){
        this.interval=interval;
        this.maxEnd=interval.getEnd();
        this.left=null;
        this.right=null;
    }
}
