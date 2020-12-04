package com.dynatrace.stha.aoc2020;

import java.util.Map;

import com.google.common.base.Splitter;

public class Passport {

	final Map<String, String> data;
	
	private Passport(Map<String, String> data) {
		this.data = data;
	}
	
	public static Passport parse(String line) {
		return new Passport(Splitter.on(' ').withKeyValueSeparator(':').split(line.trim()));
	}
	
	@Override
	public String toString() {
		return data.toString();
	}
	
	public boolean isValid() {
		return 
				data.containsKey("byr") && 
				data.containsKey("iyr") &&
				data.containsKey("eyr") &&
				data.containsKey("hgt") &&
				data.containsKey("hcl") &&
				data.containsKey("ecl") &&
				data.containsKey("pid") &&
				data.containsKey("iyr")
		;
	}
}
