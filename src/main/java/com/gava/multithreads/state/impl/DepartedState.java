package com.gava.multithreads.state.impl;

import com.gava.multithreads.entity.Plane;
import com.gava.multithreads.state.PlaneState;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DepartedState implements PlaneState {
    private static final Logger logger = LogManager.getLogger(DepartedState.class);

    @Override
    public void doAction(Plane plane) {
        logger.info("Самолет {} успешно покинул аэропорт.", plane.getId());
    }
}
