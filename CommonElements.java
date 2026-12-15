package com.arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CommonElements {
	public static void main(String[] args) {
		int arr1[] = {1,2,4,5,6};
		int arr2[] = {3,5, 6, 2,4};
		
		Map<Integer,Integer>map = new HashMap<>();
		for(int i : arr1) {
			map.put(i, map.getOrDefault(i, 0) +1);
		}
		Set<Integer> common = new HashSet<>();
		for(int i: arr2) {
			if(map.containsKey(i))
			{
				common.add(i);
			}
		}
		System.out.println(common);
		
		
	}

}
