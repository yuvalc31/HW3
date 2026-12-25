package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character,Map<String,Integer>> auxilerryMap=new HashMap<>();
		for(Map<Character,Set<String>> map:mapsList){
			for(Map.Entry<Character,Set<String>> e:map.entrySet()){
				char ch=e.getKey();
				auxilerryMap.putIfAbsent(e.getKey(),new HashMap<>() );
				Map<String,Integer> currMap=auxilerryMap.get(ch);
				for(String s:e.getValue()){
					currMap.putIfAbsent(s, 0);
					currMap.put(s,currMap.get(s)+1);
				}
			}
		}
		Map<Character,Integer>result=new HashMap<>();
		for(char ch:auxilerryMap.keySet()){
			int max=0;
			for(int cnt:auxilerryMap.get(ch).values())
				if(cnt>max)
					max=cnt;
			result.put(ch,max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result=new ArrayList<>(lst);
		Collections.sort(result,(a,b)->Double.compare(Math.cos(a%p), Math.cos(b%p)));
		return result;
	}
}
