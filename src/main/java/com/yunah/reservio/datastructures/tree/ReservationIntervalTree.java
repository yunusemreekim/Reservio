package com.yunah.reservio.datastructures.tree;

import java.time.LocalDateTime;

public class ReservationIntervalTree {
    private IntervalNode root;

    public ReservationIntervalTree(){
        this.root=null;
    }

    public void insert(LocalDateTime start, LocalDateTime end, Integer reservationId) {
        DateInterval newInterval = new DateInterval(start, end, reservationId);
        root = insertRecursive(root, newInterval);
    }

    public DateInterval findOverlappingInterval(LocalDateTime start, LocalDateTime end) {
        return searchRecursive(root, start, end);
    }

    private IntervalNode insertRecursive(IntervalNode node, DateInterval newInterval) {

        if (node == null) {
            return new IntervalNode(newInterval);
        }

        if (newInterval.getStart().isBefore(node.interval.getStart())) {
            node.left = insertRecursive(node.left, newInterval);
        }

        else {
            node.right = insertRecursive(node.right, newInterval);
        }

        updateMaxEnd(node);

        return node;
    }

    private DateInterval searchRecursive(IntervalNode node, LocalDateTime queryStart, LocalDateTime queryEnd) {

        if (node == null) {
            return null;
        }

        if (node.interval.overlaps(queryStart, queryEnd)) {
            return node.interval;
        }

        if (node.left != null && node.left.maxEnd.isAfter(queryStart)) {
            return searchRecursive(node.left, queryStart, queryEnd);
        }

        return searchRecursive(node.right, queryStart, queryEnd);
    }

    private void updateMaxEnd(IntervalNode node) {
        LocalDateTime max = node.interval.getEnd();
        if (node.left != null && node.left.maxEnd.isAfter(max)) {
            max = node.left.maxEnd;
        }
        if (node.right != null && node.right.maxEnd.isAfter(max)) {
            max = node.right.maxEnd;
        }
        node.maxEnd = max;
    }

    public void printInOrder() {
        inOrderRec(root);
        System.out.println();
    }

    public void delete(Integer reservationId,LocalDateTime start){
        root=deleteRecursive(root,reservationId,start);
    }
    public IntervalNode deleteRecursive(IntervalNode node,Integer reservationId,LocalDateTime start){
        if(node == null){
            return null;
        }

        if(start.isBefore(node.interval.getStart())){
            node.left=deleteRecursive(node.left,reservationId,start);
        } else if (start.isAfter(node.interval.getStart())) {
            node.right=deleteRecursive(node.right,reservationId,start);
        } else if (node.interval.getReservationId().equals(reservationId)) {

            if (node.left==null) return node.right;
            if (node.right==null) return node.left;

            IntervalNode successor=findMin(node.right);
            node.interval=successor.interval;
            node.right=deleteRecursive(node.right,successor.interval.getReservationId(),successor.interval.getStart());
        }else{
            node.right=deleteRecursive(node.right,reservationId,start);
        }

        if(node!=null){
            updateMaxEnd(node);
        }
        return node;
    }

    private IntervalNode findMin(IntervalNode node){
        while(node.left!=null){
            node=node.left;
        }

        return node;
    }

    private void inOrderRec(IntervalNode root) {
        if (root != null) {
            inOrderRec(root.left);
            System.out.println(root.interval + " [MaxEnd: " + root.maxEnd.toLocalTime() + "]");
            inOrderRec(root.right);
        }
    }
}
