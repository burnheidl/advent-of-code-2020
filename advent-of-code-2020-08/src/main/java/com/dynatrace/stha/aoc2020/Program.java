package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;

public class Program {

	final List<Instruction> instructions;
	final AtomicInteger accumulator = new AtomicInteger(0);
	
	Program(List<Instruction> instructions){
		this.instructions = instructions;
	}
	
	private void reset() {
		accumulator.set(0);
		for(Instruction i : instructions) {
			i.executed = false;
		}
	}
	
	AtomicInteger execute() {
		reset();
		return getInstruction(0).execute(this);
	}
	
	public Instruction getInstruction(int index) {
		if(index >= instructions.size()) {
			throw new RuntimeException("program reached its end; accumulator value: " + accumulator.get());
		}
		return this.instructions.get(index);
	}
	
	public static Program read() throws IOException {
		InputStream resourceAsStream = Program.class.getResourceAsStream("/day8.txt");
		List<Instruction> instructions = IOUtils.readLines(resourceAsStream).stream().map(Instruction::parse).collect(Collectors.toList());
		return new Program(instructions);
	}
	
	public ModifiedProgram modify(int index) {
		Instruction instruction = instructions.get(index);
		if(instruction.op == Operation.ACC) {
			return null;
		}
		return new ModifiedProgram(instructions, instruction.modify(), index);
	}
}
