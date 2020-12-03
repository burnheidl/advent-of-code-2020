package com.dynatrace.stha.aoc2020;

import java.io.IOException;

public class Day3Part1 {

	public static void main(String ... args) throws IOException {
		Grid grid = Grid.parse();
		int treecount = 0;
		Slope slope = new Slope(3, 1);
		System.out.println(slope.getTreeCount(grid));
		
	}
}
