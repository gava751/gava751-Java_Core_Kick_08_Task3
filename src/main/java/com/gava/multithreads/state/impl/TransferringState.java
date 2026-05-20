package com.gava.multithreads.state.impl;

import com.gava.multithreads.entity.Plane;
import com.gava.multithreads.singleton.Airport;
import com.gava.multithreads.state.PlaneState;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TransferringState implements PlaneState {
  private static final Logger logger = LogManager.getLogger(TransferringState.class);

  @Override
  public void doAction(Plane plane) throws InterruptedException {
    logger.info(
        "Самолет {} пристыкован. Начинается высадка ({} чел) и посадка ({} чел).",
        plane.getId(),
        plane.getArrivingPassengers(),
        plane.getDepartingPassengers());

    Airport.getInstance()
        .exchangePassengers(plane.getArrivingPassengers(), plane.getDepartingPassengers());

    TimeUnit.SECONDS.sleep(50);

    logger.info(
        "Самолет {} завершил обслуживание и освобождает гейт {}.",
        plane.getId(),
        plane.getAssignedGate().getId());

    Airport.getInstance().releaseGate(plane.getAssignedGate());
    plane.setAssignedGate(null);

    plane.setState(new DepartedState());
  }
}
