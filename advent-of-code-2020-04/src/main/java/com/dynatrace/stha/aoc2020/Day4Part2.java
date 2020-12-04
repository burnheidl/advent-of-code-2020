package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class Day4Part2 {

	public static void main(String ... args) throws IOException {
		List<Passport> passports = DataUtil.readResource().stream().map(Passport::parse).collect(Collectors.toList());
		System.out.println(passports.stream().filter(Passport::isValidPart2).count());

	}
}
