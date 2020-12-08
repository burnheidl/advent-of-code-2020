package com.dynatrace.stha.aoc2020;

public enum Operation {

	JMP,
	ACC,
	NOP
	;
	
	public static Operation parse(String str) {
		for(Operation op : Operation.values()) {
			if(str.equalsIgnoreCase(op.name())) {
				return op;
			}
		}
		return null;
	}
	
}
