package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;

public class Day8Part1 {

	public static void main(String ... args) throws IOException {
		InputStream resourceAsStream = Day8Part1.class.getResourceAsStream("/day8.txt");
		List<Instruction> instructions = IOUtils.readLines(resourceAsStream).stream().map(Instruction::parse).collect(Collectors.toList());

		final AtomicInteger accumulator = new AtomicInteger(0);
		
		instructions.get(0).execute(instructions, accumulator);
		
	}
}
