package com.gava.multithreads.entity;

import com.gava.multithreads.state.impl.DepartedState;
import com.gava.multithreads.state.PlaneState;
import com.gava.multithreads.state.impl.WaitingState;

import java.util.Objects;
import java.util.concurrent.Callable;

public class Plane implements Callable<String> {
    private final int id;
    private final int arrivingPassengers;
    private final int departingPassengers;

    private PlaneState state;
    private Gate assignedGate;

    public Plane(int id, int arrivingPassengers, int departingPassengers) {
        this.id = id;
        this.arrivingPassengers = arrivingPassengers;
        this.departingPassengers = departingPassengers;
        this.state = new WaitingState();
    }

    @Override
    public String call() throws Exception {
        while (!(state instanceof DepartedState)) {
            state.doAction(this);
        }
        state.doAction(this);

        return "Отчет: Самолет " + id + " полностью обслужен.";
    }

    public int getId() { return id; }
    public int getArrivingPassengers() { return arrivingPassengers; }
    public int getDepartingPassengers() { return departingPassengers; }
    public Gate getAssignedGate() { return assignedGate; }
    public void setAssignedGate(Gate assignedGate) { this.assignedGate = assignedGate; }
    public void setState(PlaneState state) { this.state = state; }

    @Override
    public String toString() {
        return "id:"+id+" Arriving passengers:"+arrivingPassengers+" Departing passengers:"+departingPassengers;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || !(this.getClass() ==obj.getClass()))
            return false;
        Plane other = (Plane) obj;
        return id==other.id;
    }
}