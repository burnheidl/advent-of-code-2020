package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.apache.commons.io.IOUtils;

public class Grid {
	
	private final Geology[][] geologies;
	
	private Grid(Geology[][] geologies) {
		this.geologies = geologies;
	}
	
	public static Grid parse() throws IOException {
		InputStream resourceAsStream = Grid.class.getResourceAsStream("/day3.txt");
		List<String> readLines = IOUtils.readLines(resourceAsStream);
		final int length = readLines.size();
		final int width = readLines.get(0).length();
		
		Geology[][] geologies = new Geology[length][width];
		for(int i = 0; i < readLines.size(); i++) {
			char[] ra = readLines.get(i).toCharArray();
			for(int j = 0; j < ra.length; j++) {
				geologies[i][j] = Geology.fromChar(ra[j]);
			}
		}
		Grid grid = new Grid(geologies);
		return grid;
	}
	
	public Geology get(Point point) {
		return this.geologies[point.y][point.x];
	}
	
	public int getLength() {
		return this.geologies.length;
	}
	
	public int getWidth() {
		return this.geologies[0].length;
	}
	
	@Override
	public String toString() {
		StringBuilder b = new StringBuilder();
		for(int i = 0; i < getLength(); i++) {
			for(int j = 0; j < getWidth(); j++) {
				b.append(this.geologies[i][j].ch);
			}
			b.append("\n");
		}
		return b.toString();
	}
}
