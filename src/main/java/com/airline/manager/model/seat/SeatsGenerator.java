package com.airline.manager.model.seat;

import java.util.HashSet;
import java.util.Set;

public class SeatsGenerator {

	public Set<Seat> createSeats(int rows, int seatsInRow, int firstRowNumber) {
		Set<Seat> seats = new HashSet<>();

		for (int row = 0; row < rows; row++) {
			int rowNumber = firstRowNumber + row;

			for (int seatIndex = 0; seatIndex < seatsInRow; seatIndex++) {
				char seatLetter = (char) ('A' + seatIndex);
				seats.add(new Seat(rowNumber + String.valueOf(seatLetter)));
			}
		}

		return seats;
	}
}
