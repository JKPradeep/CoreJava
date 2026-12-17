package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountElements {
	
	// Given a list of integers, find the total number of elements present in the list using Stream�functions?
	public static void main(String[] args) {
		List<Integer> ar = Arrays.asList(1,2,23,4);
		System.out.println(ar.stream().count());
	}

}
