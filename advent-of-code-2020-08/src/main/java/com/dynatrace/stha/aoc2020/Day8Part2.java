package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.List;

import com.google.common.collect.Lists;

public class Day8Part2 {

	public static void main(String ... args) throws IOException {
		Program program = Program.read();
		createVariations(program).forEach(Program::execute);
		
	}
	
	private static List<Program> createVariations(Program program){
		List<Program> programs = Lists.newArrayList();
		for(int i = 0; i < program.instructions.size(); i++) {
			ModifiedProgram modifiedProgram = program.modify(i);
			if(modifiedProgram != null) {
				programs.add(modifiedProgram);
			}
		}
		return programs;
	}
}
