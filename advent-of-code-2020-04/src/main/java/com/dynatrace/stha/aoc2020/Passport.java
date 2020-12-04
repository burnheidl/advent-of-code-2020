package com.dynatrace.stha.aoc2020;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;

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
	
	public boolean isValidPart1() {
		return 
				data.containsKey("byr") && 
				data.containsKey("iyr") &&
				data.containsKey("eyr") &&
				data.containsKey("hgt") &&
				data.containsKey("hcl") &&
				data.containsKey("ecl") &&
				data.containsKey("pid")
		;
	}
	
	public boolean isValidPart2() {
		return 
				isValidPart1() &&
				isValidBirthYear() && 
				isValidIssueYear() && 
				isValidExpirationYear() && 
				isValidHeight() && 
				isValidHairColor() &&
				isValidEyeColor() &&
				isValidPassportId()
		;
	}
	
	private boolean isValidBirthYear() {
		Integer birthYear = Ints.tryParse(data.get("byr"));
		return birthYear >= 1920 && birthYear <= 2002;
	}
	
	private boolean isValidIssueYear() {
		Integer issueYear = Ints.tryParse(data.get("iyr"));
		return issueYear >= 2010 && issueYear <= 2020;
	}
	
	private boolean isValidExpirationYear() {
		Integer expirationYear = Ints.tryParse(data.get("eyr"));
		return expirationYear >= 2020 && expirationYear <= 2030;
	}
	
	private boolean isValidHeight() {
		String heightString = data.get("hgt");
		if(heightString.endsWith("cm")) {
			int cms = Ints.tryParse(StringUtils.remove(heightString, "cm"));
			return cms >= 150 && cms <= 193;
		} else if(heightString.endsWith("in")) {
			int ins = Ints.tryParse(StringUtils.remove(heightString, "in"));
			return ins >= 59 && ins <= 76;
		} else {
			return false;
		}
	}
	
	private boolean isValidHairColor() {
		String hairColorString = data.get("hcl");
		if(!hairColorString.startsWith("#") || hairColorString.length() != 7) {
			return false;
		}
		try {
			Integer.parseInt(hairColorString.substring(1), 16);
			return true;
		} catch(NumberFormatException ex) {
			return false;
		}
	}
	
	private static final List<String> VALID_EYE_COLORS = ImmutableList.<String>of("amb", "blu", "brn", "gry", "grn", "hzl", "oth");
	
	private boolean isValidEyeColor() {
		return VALID_EYE_COLORS.contains(data.get("ecl"));
	}
	
	private boolean isValidPassportId() {
		String passportId = data.get("pid");
		if(passportId.length() != 9) {
			return false;
		}
		try {
			Integer.parseInt(passportId.substring(1));
			return true;
		} catch(NumberFormatException ex) {
			return false;
		}
	}
}