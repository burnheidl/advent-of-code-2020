package com.dynatrace.stha.aoc2020;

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
	
	public Instruction modify() {
		switch(this.op) {
			case ACC:
				return this;
			case JMP:
				return new Instruction(Operation.NOP, i);
			case NOP:
				return new Instruction(Operation.JMP, i);
			default:
				throw new RuntimeException();
		}
	}
	
	public static Instruction parse(String str) {
		int blankIdx = str.indexOf(' ');
		return new Instruction(Operation.parse(str.substring(0, blankIdx)), Integer.parseInt(str.substring(blankIdx + 1)));
	}
	
	public AtomicInteger execute(Program program) {
		return execute(program, 0);
	}
	
	private AtomicInteger execute(Program program, int pos) {
		if(executed) {
			return program.accumulator;
		}
		executed = true;
		switch(op) {
			case ACC: {
				program.accumulator.addAndGet(i);
				return program.getInstruction(pos + 1).execute(program, pos+1);
			}
			case JMP: {
				return program.getInstruction(pos + i).execute(program, pos+i);
			}
			case NOP: {
				return program.getInstruction(pos + 1).execute(program, pos+1);
			}
		}
		throw new RuntimeException();
	}
}
