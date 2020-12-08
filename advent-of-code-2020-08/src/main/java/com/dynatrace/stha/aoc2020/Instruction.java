package com.dynatrace.stha.aoc2020;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Instruction {

	final Operation op;
	final int i;
	boolean executed = false;
	
	private Instruction(Operation op, int i) {
		this.op = op;
		this.i = i;
	}
	
	@Override
	public String toString() {
		return op + " " + i;
	}
	
	public static Instruction parse(String str) {
		int blankIdx = str.indexOf(' ');
		return new Instruction(Operation.parse(str.substring(0, blankIdx)), Integer.parseInt(str.substring(blankIdx + 1)));
	}
	
	public void execute(List<Instruction> instructions, AtomicInteger accumulator) {
		execute(instructions, accumulator, 0);
	}
	
	private void execute(List<Instruction> instructions, AtomicInteger accumulator, int pos) {
		if(executed) {
			throw new RuntimeException(toString() + " has already been executed. accumulator value: " + accumulator.get());
		}
		executed = true;
		switch(op) {
			case ACC: {
				accumulator.addAndGet(i);
				instructions.get(pos + 1).execute(instructions, accumulator, pos+1);
				break;
			}
			case JMP: {
				instructions.get(pos + i).execute(instructions, accumulator, pos+i);
				break;
			}
			case NOP: {
				instructions.get(pos + 1).execute(instructions, accumulator, pos+1);
				break;
			}
		}
	}
}
