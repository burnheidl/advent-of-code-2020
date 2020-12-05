package com.dynatrace.stha.aoc2020;

public class Seat {
	
	final int row;
	final int column;
	
	private Seat(int row, int column) {
		this.row = row;
		this.column = column;
	}
	
	public int getSeatId() {
		return row * 8 + column;
	}
	
	public int getRow() {
		return row;
	}
	
	@Override
	public String toString() {
		return "row " + row + ", column " + column + " (seatId " + getSeatId() + ")";
	}
	
	public static Seat parse(String boarding) {
		
		int row = Integer.parseInt(boarding.substring(0, 7).replace('F', '0').replace('B', '1'), 2);
		int column = Integer.parseInt(boarding.substring(7).replace('R', '1').replace('L', '0'), 2);
		
		return new Seat(row, column);
	}
	
	public static Seat fromSeatId(int seatId) {
		int row = seatId / 8;
		int column = seatId % 8;
		return new Seat(row, column);
	}
}