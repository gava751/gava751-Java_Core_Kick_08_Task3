package com.gava.multithreads.singleton;

import com.gava.multithreads.entity.Gate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Airport {
    private static final Logger logger = LogManager.getLogger(Airport.class);

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition gateCondition = lock.newCondition();
    private final Condition capacityCondition = lock.newCondition();

    private final Deque<Gate> availableGates = new ArrayDeque<>();
    private int maxTerminalCapacity;
    private int currentTerminalPassengers = 0;

    private Airport() {
    }

    private static class AirportHolder {
        private static final Airport INSTANCE = new Airport();
    }

    public static Airport getInstance() {
        return AirportHolder.INSTANCE;
    }

    public void init(int gatesCount, int maxCapacity) {
        this.maxTerminalCapacity = maxCapacity;
        for (int i = 1; i <= gatesCount; i++) {
            availableGates.add(new Gate(i));
        }
        logger.info("Аэропорт инициализирован. Гейтов: {}, Вместимость терминала: {}", gatesCount, maxCapacity);
    }

    public Gate acquireGate() throws InterruptedException {
        lock.lock();
        try {
            while (availableGates.isEmpty()) {
                gateCondition.await();
            }
            return availableGates.poll();
        } finally {
            lock.unlock();
        }
    }

    public void releaseGate(Gate gate) {
        lock.lock();
        try {
            availableGates.add(gate);
            gateCondition.signal();
        } finally {
            lock.unlock();
        }
    }

    public void exchangePassengers(int arrivingToTerminal, int departingFromTerminal) throws InterruptedException {
        lock.lock();
        try {
            while (currentTerminalPassengers + arrivingToTerminal > maxTerminalCapacity) {
                logger.info("Не хватает места в терминале. Самолет ждет.");
                capacityCondition.await();
            }

            currentTerminalPassengers += arrivingToTerminal;
            currentTerminalPassengers -= departingFromTerminal;

            if (currentTerminalPassengers < 0) {
                currentTerminalPassengers = 0;
            }

            logger.info("Обмен пассажирами завершен. Сейчас людей в терминале: {} / {}",
                    currentTerminalPassengers, maxTerminalCapacity);

            capacityCondition.signalAll();
        } finally {
            lock.unlock();
        }
    }
}