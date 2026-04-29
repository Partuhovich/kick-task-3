package org.partapp.threadsapp.state.impl;

import org.partapp.threadsapp.entity.Car;
import org.partapp.threadsapp.entity.ParkingLot;
import org.partapp.threadsapp.exeption.CustomException;
import org.partapp.threadsapp.state.ParkingState;


public class NotParkedState implements ParkingState {

  @Override
  public ParkingState doAction() throws CustomException {
    boolean parked = ParkingLot.getInstance().add();
    if(parked){
      return new ParkedState();
    }
    return this;
  }
}
