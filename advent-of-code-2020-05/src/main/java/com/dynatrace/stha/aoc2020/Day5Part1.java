package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.Optional;

import org.apache.commons.io.IOUtils;

public class Day5Part1 {

	public static void main(String ... args) throws IOException {
		
		Optional<Seat> seat = IOUtils.readLines(Day5Part1.class.getResourceAsStream("/day5.txt"))
			.stream()
			.map(Seat::parse)
			.sorted((s1, s2) -> s2.getSeatId() - s1.getSeatId())
			.findFirst();

		System.out.println(seat.get().getSeatId());
		
		
	}
}
