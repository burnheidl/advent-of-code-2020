package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;

public class Day7Part2 {

	
	public static void main(String ... args) throws IOException {
		InputStream resourceAsStream = Day7Part1.class.getResourceAsStream("/day7.txt");
		IOUtils.readLines(resourceAsStream).stream().map(Bag::parse).collect(Collectors.toList());
		
		System.out.println(BagRegistry.get("shiny gold").getNrContainedBags() - 1);

	}
}
