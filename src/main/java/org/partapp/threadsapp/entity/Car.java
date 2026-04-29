package org.partapp.threadsapp.entity;


import org.partapp.threadsapp.exeption.CustomException;
import org.partapp.threadsapp.state.ParkingState;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class Car implements Callable<String> {

  private ParkingState state;

  public Car(ParkingState initialState) {
    this.state = initialState;
  }

  @Override
  public String call() throws CustomException {
    boolean success = false;

    while(!success) {
      try {
        ParkingState newState = state.doAction();
        if(newState != state) {
          success = true;
          state = newState;
        } else {
          TimeUnit.SECONDS.sleep(1);
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new CustomException("Thread interrupted", e);
      }
    }

    return "Car successfully moved";
  }
}
