package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;

public class Day5Part2 {

	public static void main(String ... args) throws IOException {
		List<Integer> collect = IOUtils.readLines(Day5Part1.class.getResourceAsStream("/day5.txt"))
				.stream()
				.map(Seat::parse)
				.filter(seat -> seat.getRow() > 0)
				.map(Seat::getSeatId)
				.collect(Collectors.toList());
		
		for(int i = 0; i <= 951; i++) { // 951 from part 1
			if(!collect.contains(i)) {
				System.out.println("seat " + Seat.fromSeatId(i) + " is empty");
			}
		}
	}
}
