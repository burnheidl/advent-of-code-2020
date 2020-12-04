package com.dynatrace.stha.aoc2020;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;

public class DataUtil {

	public static List<String> readResource() throws IOException{
		InputStream resourceAsStream = DataUtil.class.getResourceAsStream("/day4.txt");
		List<String> readLines = IOUtils.readLines(resourceAsStream);
		final List<StringBuilder> data = Lists.newArrayList();
		StringBuilder b = new StringBuilder();
		data.add(b);
		for(String line : readLines) {
			if(Strings.isNullOrEmpty(line)) {
				b = new StringBuilder();
				data.add(b);
			} else {
				b.append(" ").append(line);
			}
		}
		return data.stream().map(StringBuilder::toString).filter(StringUtils::isNotEmpty).collect(Collectors.toList());
	}
}
