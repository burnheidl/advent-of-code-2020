package com.dynatrace.stha.aoc2020;

public class Point {

	final int x;
	final int y;
	
	Point(int x, int y){
		this.x = x;
		this.y = y;
	}
	
	@Override
	public String toString() {
		return "(" + x + "," + y + ")";
	}
}
