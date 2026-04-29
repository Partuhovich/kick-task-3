package org.partapp.threadsapp.entity;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.partapp.threadsapp.exeption.CustomException;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingLot {
  private static final Logger logger = LogManager.getLogger();
  private static final ReentrantLock lock = new ReentrantLock();
  private static ParkingLot instance;
  private static AtomicBoolean created = new AtomicBoolean(false);
  private final int MAX_CAPACITY = 10;
  private int usedCapacity;

  private ParkingLot() {
    this.usedCapacity = 0;
    logger.info("Parking lot opened");
  }

  public static ParkingLot getInstance() {
    if (!created.get()) {
      try {
        lock.lock();
        if (created.compareAndSet(false, true)) {
          instance = new ParkingLot();
        }
      } finally {
        lock.unlock();
      }
    }
    return instance;
  }

  public boolean add() throws CustomException {
    lock.lock();
    try {
      if (usedCapacity < MAX_CAPACITY) {
        TimeUnit.SECONDS.sleep(1);
        usedCapacity++;
        logger.info("Car parked");
        return true;
      } else {
        logger.warn("Parking lot is full");
        return false;
      }
    } catch (InterruptedException e) {
      throw new CustomException(e);
    } finally {
      lock.unlock();
    }
  }

  public boolean remove() throws CustomException {
    lock.lock();
    try {
      if (usedCapacity > 0) {
        TimeUnit.SECONDS.sleep(1);
        usedCapacity--;
        logger.info("Car unparked");
        return true;
      } else {
        logger.warn("Parking lot is empty");
        return false;
      }
    } catch (InterruptedException e) {
      throw new CustomException(e);
    } finally {
      lock.unlock();
    }
  }
}
