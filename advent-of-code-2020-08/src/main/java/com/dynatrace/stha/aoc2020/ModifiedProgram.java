package com.dynatrace.stha.aoc2020;

import java.util.List;

public class ModifiedProgram extends Program {
	
	final Instruction modifiedInstruction;
	final int pos;

	ModifiedProgram(List<Instruction> instructions, Instruction modifiedInstruction, int pos) {
		super(instructions);
		this.modifiedInstruction = modifiedInstruction;
		this.pos = pos;
	}
	
	
	@Override
	public Instruction getInstruction(int index) {
		if(this.pos == index) {
			return this.modifiedInstruction;
		}
		return super.getInstruction(index);
	}
	
	@Override
	public String toString() {
		return "program with modified instruction " + modifiedInstruction + " at pos " + pos;
	}
}
