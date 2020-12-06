package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class Day6Part1 {

	public static void main(String ... args) throws IOException {
		final AtomicInteger cnt = new AtomicInteger(0); 
		GroupAnswer.read().stream().forEach(answer -> cnt.addAndGet(answer.getNrAnyoneAnsweredYes()));
		System.out.println(cnt);
	}
}
