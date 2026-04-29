package org.partapp.threadsapp.state;

import org.partapp.threadsapp.entity.Car;
import org.partapp.threadsapp.exeption.CustomException;

public interface ParkingState {
  ParkingState doAction() throws CustomException;
}
