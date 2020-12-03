package com.dynatrace.stha.aoc2020;

public class Slope {

	private Point point;
	
	private final int toRight;
	private final int down;
	
	public Slope(int toRight, int down) {
		this.point = new Point(0, 0); // start at top left
		this.toRight = toRight;
		this.down = down;
	}
	
	private Point nextPoint(Grid grid) {
		if(point.y >= grid.getLength() - 1) {
			return null;
		}
		// 3 to the right, 1 down
		Point newPoint = new Point(((point.x + toRight) % grid.getWidth()), point.y + down);
		this.point = newPoint;
		return point;
	}
	
	public long getTreeCount(Grid grid) {
		long treecount = 0;
		for(Point p = point; p != null; p = nextPoint(grid)) {
			Geology geology = grid.get(p);
			if(geology == Geology.TREE) {
				treecount++;
			}
		}
		return treecount;
	}
}
