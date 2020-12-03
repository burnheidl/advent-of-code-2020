package com.dynatrace.stha.aoc2020;

public class Slope {

	private Point point;
	
	public Slope() {
		this.point = new Point(0, 0); // start at top left
	}
	
	public Point nextPoint(Grid grid) {
		if(point.y >= grid.getLength() - 1) {
			return null;
		}
		// 3 to the right, 1 down
		Point newPoint = new Point(((point.x + 3) % grid.getWidth()), point.y + 1);
		this.point = newPoint;
		return point;
	}
	
	public Point getPoint() {
		return point;
	}
}
