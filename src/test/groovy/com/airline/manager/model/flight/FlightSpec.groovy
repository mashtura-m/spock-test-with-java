package com.airline.manager.model.flight

import com.airline.manager.model.seat.Seat
import spock.lang.Specification
import com.airline.manager.model.seat.NoSeatAvailableException;

class FlightSpec extends Specification {

	def "should reserve available seat"() {
		given:
			Flight flight = FlightBuilder.aFlight().addSeats(Grade.ECONOMY).createFlight()
		when:
			Seat reservedSeat = flight.reserveSeat(Grade.ECONOMY)
		then:
			reservedSeat.status == Seat.Status.RESERVED
	}
	def "should throw exception when no seats are available"() {
		given:
		Flight flight = FlightBuilder.aFlight()
				.addSeats(Grade.ECONOMY)
				.createFlight()

		// Reserve both seats
		flight.reserveSeat(Grade.ECONOMY)
		flight.reserveSeat(Grade.ECONOMY)

		when:
		flight.reserveSeat(Grade.ECONOMY)

		then:
		thrown(NoSeatAvailableException)
	}

}
