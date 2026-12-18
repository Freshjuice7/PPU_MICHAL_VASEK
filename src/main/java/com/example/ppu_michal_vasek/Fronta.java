package com.example.ppu_michal_vasek;

public class Fronta {
    private final Automobil[] automobily;
    private final int capacity;
    private int front;
    private int rear;
    private int size;

    Fronta(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be a positive integer");
        }
        this.capacity = capacity;
        this.automobily = new Automobil[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getFront() {
        return front;
    }

    public int getRear() {
        return rear;
    }

    public int size() {
        return size;
    }

    public String add(Automobil zak) {
        if (plna()) {
            return "Fronta je plná.";
        }
        rear = (rear + 1) % capacity;
        automobily[rear] = zak;
        size++;
        return "Auto bylo přidáno do fronty.";
    }

    public Automobil remove() {
        if (prazdne()) {
            return null;
        }
        Automobil temp = automobily[front];
        automobily[front] = null;
        front = (front + 1) % capacity;
        size--;
        return temp;
    }

    public String clean() {
        if (prazdne()) {
            return "Fronta je prázdná.";
        }
        String message = automobily[front].toString();
        remove();
        return message;
    }

    public String print() {
        if (prazdne()) {
            return "Fronta je prázdná.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            sb.append(automobily[index]).append(" \n");
        }
        return sb.toString();
    }

    public Automobil getAutomobil(int index) {
        if (index < 0 || index >= capacity || automobily[index] == null) {
            throw new IndexOutOfBoundsException("Neplatný index ve frontě: " + index);
        }
        return automobily[index];
    }

    public boolean plna() {
        return size == capacity;
    }

    public boolean prazdne() {
        return size == 0;
    }
}