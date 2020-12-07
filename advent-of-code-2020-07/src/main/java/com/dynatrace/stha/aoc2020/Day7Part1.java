package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;

public class Day7Part1 {

	public static void main(String ... args) throws IOException {
		InputStream resourceAsStream = Day7Part1.class.getResourceAsStream("/day7.txt");
		IOUtils.readLines(resourceAsStream).stream().map(Bag::parse).collect(Collectors.toList());

		Set<Bag> containedBy = BagRegistry.get("shiny gold").getContainedBy();
		System.out.println(containedBy.size());
		
	}
}
