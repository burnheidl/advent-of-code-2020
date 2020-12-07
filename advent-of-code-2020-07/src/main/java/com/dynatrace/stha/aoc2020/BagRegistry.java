package com.dynatrace.stha.aoc2020;

import java.util.Map;

import com.google.common.collect.Maps;

public class BagRegistry {

	
	static final Map<String, Bag> REGISTRY = Maps.newHashMap();
	
	static Bag get(String color) {
		if(!REGISTRY.containsKey(color)) {
			REGISTRY.put(color, new Bag(color));
		}
		return REGISTRY.get(color);
	}
	
	static void print() {
		REGISTRY.values().forEach(System.out::println);
	}
}
