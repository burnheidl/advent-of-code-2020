package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.io.IOUtils;

import com.google.common.primitives.Ints;

public class Day1Part1 {

	public static void main(String ... args) throws IOException {
		InputStream resourceAsStream = Day1Part1.class.getResourceAsStream("/day1.txt");
		Integer[] numbers = IOUtils.readLines(resourceAsStream).stream().map(Ints::tryParse).toArray(Integer[]::new);
		for(int i = 0; i < numbers.length; i++) {
			for(int j = i + 1; j < numbers.length; j++) {
				if(numbers[i] + numbers[j] == 2020) {
					System.out.println(String.format("found %d + %d = 2020", numbers[i], numbers[j]));
					System.out.println("multiplied: " + (numbers[i] * numbers[j]));
					return;
				}
			}
		}
	}
}
