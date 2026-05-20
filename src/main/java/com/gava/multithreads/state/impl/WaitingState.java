package com.gava.multithreads.state.impl;

import com.gava.multithreads.state.PlaneState;
import com.gava.multithreads.entity.Gate;
import com.gava.multithreads.entity.Plane;
import com.gava.multithreads.singleton.Airport;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;

public class WaitingState implements PlaneState {

    private static final Logger logger = LogManager.getLogger(WaitingState.class);

    @Override
    public void doAction(Plane plane) throws InterruptedException {
        logger.info("Самолет {} ожидает свободный гейт...", plane.getId());

        Gate gate = Airport.getInstance().acquireGate();
        plane.setAssignedGate(gate);

        logger.info("Самолету {} назначен гейт {}. Начинается руление.", plane.getId(), gate.getId());
        TimeUnit.SECONDS.sleep(20);

        plane.setState(new TransferringState());
    }
}
