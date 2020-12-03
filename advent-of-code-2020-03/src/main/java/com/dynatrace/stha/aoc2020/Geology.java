package com.dynatrace.stha.aoc2020;

public enum Geology {

	TREE('#'),
	PLAIN('.')
	;
	
	Geology(char ch){
		this.ch = ch;
	}
	
	static Geology fromChar(char ch) {
		return ch == '#' ? TREE : PLAIN;
	}
	
	final char ch;
}
