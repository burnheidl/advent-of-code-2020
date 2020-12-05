package com.dynatrace.stha.aoc2020;

public class Seat {
	
	final static int ROWS = 128;

	final int row;
	final int column;
	
	private Seat(int row, int column) {
		this.row = row;
		this.column = column;
	}
	
	public int getSeatId() {
		return row * 8 + column;
	}
	
	@Override
	public String toString() {
		return "row " + row + ", column " + column;
	}
	
	public static Seat parse(String boarding) {
		
		int row = Integer.parseInt(boarding.substring(0, 7).replace('F', '0').replace('B', '1'), 2);
		int column = Integer.parseInt(boarding.substring(7).replace('R', '1').replace('L', '0'), 2);
		
		return new Seat(row, column);
	}
}