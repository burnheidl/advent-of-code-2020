package com.dynatrace.stha.aoc2020;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;

public class Bag {

	final String color;
	final Map<Bag, Integer> containments = Maps.newHashMap();
	final List<Bag> containedBy = Lists.newArrayList();
	
	Bag(String color) {
		this.color = color;
	}
	
	@Override
	public String toString() {
		StringBuilder b = new StringBuilder();
		b.append("color: ").append(color).append("\n");
		for (Entry<Bag, Integer> entry : containments.entrySet()) {
			b.append("\t").append(entry.getKey().color).append(": ").append(entry.getValue()).append("\n");
		}
		return b.toString();
	}
	
	public Set<Bag> getContainedBy(){
		Set<Bag> bags = Sets.newHashSet();
		containedBy(bags);
		return bags;
	}
	
	private void containedBy(Set<Bag> bags){
		for(Bag bag : containedBy) {
			bags.add(bag);
			bag.containedBy(bags);
		}
	}
	
	public int getNrContainedBags() {
		int cnt = 1;
		for (Entry<Bag, Integer> entry : containments.entrySet()) {
			cnt += entry.getValue() * entry.getKey().getNrContainedBags();
		}
		return cnt;
	}
	
	static Bag parse(String entry) {
		String color = StringUtils.trim(StringUtils.substringBefore(entry, "contain").replace("bags", ""));
		String containmentString = StringUtils.stripEnd(StringUtils.substringAfter(entry, "contain"), ".").trim();
		Bag bag = BagRegistry.get(color);
		for(String s : Splitter.on(',').split(containmentString)){
			s = s.replace("bags", "").replace("bag", "").trim();
			int spaceIdx = s.indexOf(' ');
			Bag b = BagRegistry.get(s.substring(spaceIdx + 1));
			b.containedBy.add(bag);
			Integer tryParse = Ints.tryParse(s.substring(0, spaceIdx));
			bag.containments.put(b, tryParse == null ? 0 : tryParse.intValue());
		}
		return bag;
	}
}
