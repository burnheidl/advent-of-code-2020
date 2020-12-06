package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class Day6Part2 {

	public static void main(String ... args) throws IOException {
		final AtomicInteger cnt = new AtomicInteger(0); 
		GroupAnswer.read().stream().forEach(answer -> cnt.addAndGet(answer.getNrEveryOneAnsweredYes()));
		System.out.println(cnt);
	}
}
