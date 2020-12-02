package com.dynatrace.stha.aoc2020;

import org.apache.commons.lang3.StringUtils;

import com.google.common.primitives.Ints;

public class Entry {

	final int min;
	final int max;
	final char ch;
	final String pwd;
	
	public static Entry parse(String line) { // e.g- 0-15 h: sdbhvbhfjhwllmrp
		String min = StringUtils.substringBefore(line, "-");
		String max = StringUtils.substringBetween(line, "-", " ");
		
		String substring = StringUtils.trim(StringUtils.substringBetween(line, max, ":"));
		String pwd = StringUtils.trim(StringUtils.substringAfter(line, ":"));
		
		return new Entry(Ints.tryParse(min), Ints.tryParse(max), substring.charAt(0), pwd);
	}
	
	private Entry(int min, int max, char ch, String pwd) {
		this.min = Math.min(min, max);
		this.max = Math.max(min, max);
		this.ch = ch;
		this.pwd = pwd;
	}
	
	public boolean isValidPart1() {
		int cnt = StringUtils.countMatches(pwd, ch);
		return cnt >= min && cnt <= max;
	}
	
	public boolean isValidPart2() {
		try {
			char firstChar = pwd.charAt(min-1);
			char lastChar = pwd.charAt(max-1);
			if(firstChar == ch && lastChar == ch) {
				return false;
			}
			return firstChar == ch || lastChar == ch;
		} catch(Throwable t) {
			return false;
		}
	}
}
