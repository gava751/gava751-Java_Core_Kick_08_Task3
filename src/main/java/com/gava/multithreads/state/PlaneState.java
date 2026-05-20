package com.gava.multithreads.state;

import com.gava.multithreads.entity.Plane;

public interface PlaneState {
    void doAction(Plane plane) throws InterruptedException;
}