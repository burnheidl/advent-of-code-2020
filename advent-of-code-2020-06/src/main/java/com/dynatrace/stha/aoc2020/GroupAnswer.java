package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;

import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;

public class GroupAnswer {

	static final char SEPARATOR = ',';
	
	final List<String> answers;
	
	private GroupAnswer(List<String> answers) {
		this.answers = answers;
	}
	
	public static GroupAnswer parse(StringBuilder builder) {
		return parse(builder.toString());
	}

	
	public static GroupAnswer parse(String answer) {
		return new GroupAnswer(Splitter.on(SEPARATOR).splitToList(answer));
	}
	
	public static List<GroupAnswer> read() throws IOException{
		List<String> lines = IOUtils.readLines(GroupAnswer.class.getResourceAsStream("/day6.txt"));
		final List<StringBuilder> data = Lists.newArrayList();
		StringBuilder b = new StringBuilder();
		data.add(b);
		for(String line : lines) {
			if(Strings.isNullOrEmpty(line)) {
				b = new StringBuilder();
				data.add(b);
			} else {
				b.append(SEPARATOR).append(line);
			}
		}
		return data.stream().map(GroupAnswer::parse).collect(Collectors.toList());
	}
	
	public int getNrYesAnswers() {
		Set<Character> chars = Sets.newHashSet();
		for(String answer : answers) {
			List<Character> charList = answer.chars().mapToObj(e->(char)e).collect(Collectors.toList());
			chars.addAll(charList);
		}
		return chars.size();
	}
}
