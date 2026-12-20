package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet()) {
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> innerMap = counts.get(c);
				for (String s : map.get(c)) {
					if (innerMap.containsKey(s)) {
						innerMap.put(s, innerMap.get(s) + 1);
					} else {
						innerMap.put(s, 1);
					}
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counts.keySet()) {
			int maxCount = 0;
			for (int count : counts.get(c).values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(c, maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};
		Collections.sort(result, comparator);
		return result;
	}
}
