package com.dynatrace.stha.aoc2020;

import java.io.IOException;

public class Day3Part2 {

	public static void main(String ... args) throws IOException {
		Grid grid = Grid.parse();
		long multiplied = 1;
		multiplied *= new Slope(1, 1).getTreeCount(grid);
		multiplied *= new Slope(3, 1).getTreeCount(grid);
		multiplied *= new Slope(5, 1).getTreeCount(grid);
		multiplied *= new Slope(7, 1).getTreeCount(grid);
		multiplied *= new Slope(1, 2).getTreeCount(grid);
		
		System.out.println(multiplied);
	}
}