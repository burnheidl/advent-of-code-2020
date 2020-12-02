package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.io.IOUtils;

public class Day2Part2 {

	public static void main(String ... args) throws IOException {
		InputStream resourceAsStream = Day2Part1.class.getResourceAsStream("/day2.txt");
		long count = IOUtils.readLines(resourceAsStream).stream().map(Entry::parse).filter(Entry::isValidPart2).count();
		System.out.println(count);

	}
}
