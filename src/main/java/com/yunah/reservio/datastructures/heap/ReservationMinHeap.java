package com.yunah.reservio.datastructures.heap;

import com.yunah.reservio.entities.Reservation;
import java.util.ArrayList;
import java.util.List;

public class ReservationMinHeap {

    private List<Reservation> heap;

    public ReservationMinHeap() {
        this.heap = new ArrayList<>();
    }

    public void insert(Reservation reservation) {
        heap.add(reservation);
        heapifyUp(heap.size() - 1);
    }

    public Reservation extractMin() {
        if (heap.isEmpty()) return null;

        Reservation min = heap.get(0);
        Reservation lastItem = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastItem);
            heapifyDown(0);
        }

        return min;
    }

    public Reservation peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    private void heapifyUp(int index) {
        int parentIndex = (index - 1) / 2;

        while (index > 0 && heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    private void heapifyDown(int index) {
        int smallest = index;
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        if (leftChild < heap.size() && heap.get(leftChild).compareTo(heap.get(smallest)) < 0) {
            smallest = leftChild;
        }

        if (rightChild < heap.size() && heap.get(rightChild).compareTo(heap.get(smallest)) < 0) {
            smallest = rightChild;
        }

        if (smallest != index) {
            swap(index, smallest);
            heapifyDown(smallest);
        }
    }

    private void swap(int i, int j) {
        Reservation temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}

