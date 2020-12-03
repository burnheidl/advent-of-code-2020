package com.dynatrace.stha.aoc2020;

import java.io.IOException;

public class Day3Part1 {

	public static void main(String ... args) throws IOException {
		Grid grid = Grid.parse();
		int treecount = 0;
		Slope slope = new Slope();
		
		for(Point p = slope.getPoint(); p != null; p = slope.nextPoint(grid)) {
			Geology geology = grid.get(p);
			if(geology == Geology.TREE) {
				treecount++;
			}
			
		}
		System.out.println(treecount);
	}
}
