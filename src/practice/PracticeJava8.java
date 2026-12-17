package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;



public class PracticeJava8 {

	public static void main(String[] args) {
		// Given an Employee class having Attribute ID, name, salary, gender, designation
		// write a program to count no. of male and female employees in java8

		List<Employee> emps = new ArrayList<Employee>();
		emps.add(new Employee(1,"Deepu",25000,"male","teacher"));
		emps.add(new Employee(101, "Kasi", 32092, "Male", "TeamLead"));
		emps.add(new Employee(102, "Leela", 33092, "Female", "Software"));
		emps.add(new Employee(1,"Deepu",25000,"male","teacher"));
		// find distinct employees from the list
		List<Employee> newem = emps.stream().distinct().toList();


		System.out.println(newem);

		/////////////////////////////////////////

		System.out.println(emps.stream().filter(e -> e.getGender().equalsIgnoreCase("male")).count());
		System.out.println(emps.stream().filter(e -> e.getGender().equalsIgnoreCase("female")).count());

		Map<String,Long> mp = emps.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		System.out.println(mp);

		//// Count No. of Occurrences of words in String using Java 8

		String str = "Ineed a pen and a pen found";

		String[] sl = str.split(" ");
		List<String> stringlist = Arrays.asList(sl);
		System.out.println(stringlist.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));

		//duplicate characters in string

		String st = "KasiPradeep";

		Arrays.stream(st.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().
		stream().filter((ent)-> (ent.getValue()>1)).forEach(System.out::println);


		// Given a String, find the first non-repeated character in it using Stream�functions?
		// Given a String, find the first repeated character in it using Stream�functions
		System.out.println(Arrays.stream(str.split("")).filter(ch -> str.indexOf(ch) != str.lastIndexOf(ch)).findFirst().get());

		System.out.println(Arrays.stream(str.split("")).filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch)).findFirst().get());


		/// Given a list of integers, find out all the even numbers exist in the list using Stream�functions 

		List<Integer> al = Arrays.asList(2,3,5,2,1,6,1,8);
		al.stream().filter(a -> (a%2 ==0)).forEach(System.out::println);

		//// Given a list of integers, find out all the numbers starting with 1 using Stream�functions?

		List<Integer> ars = Arrays.asList(45,67,88,99,102,101);
		ars.stream().map(as->as+"").filter(nr->nr.startsWith("1")).forEach(System.out::println);


		// Given the list of integers, find the first element of the list using�Stream�function
		List<Integer> alf = Arrays.asList(21,3,5,2,1,6,1,8);

		System.out.println(alf.stream().findFirst().get());

		/// Find the Duplicates Elements in given IntegerList using Java8 Stream
		List<Integer> dup  = Arrays.asList(3456,67,89,45,98,67,45);

		dup.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().
		stream().filter(en->en.getValue()>1).forEach(System.out::println);


		Set<Integer> s = new HashSet<>();
		System.out.println(dup.stream().filter(ss-> !s.add(ss)).toList());

		//// Given a List of String, find the Strings whose length > 4 

		String names = "Leela Krishna Sree Deep Jall";
		System.out.println(Arrays.stream(names.split(" ")).filter(name->name.length()>4).toList());

		//Flatmap demo

		List<String> list1 = Arrays.asList("Hyd","Chennai");
		List<String> list2 = Arrays.asList("Bangalore","Pune");
		List<List<String>> list3 = List.of(list1,list2);

		System.out.println(list3.stream().flatMap(List::stream).map(city-> city+" city").toList());

		// Need distinct characters from all CollectionObjects using Map and FlatMap
		List<String> listnames = Arrays.asList("kasipradeep", "leelajalla", "kasipradeep");	
		System.out.println(listnames.stream().map(chr->chr.split("")).flatMap(Arrays::stream).distinct().toList());

		//// Reverse a String using Java8

		String rs = "I love my country";
		StringBuilder sb = new StringBuilder(rs).reverse();
		System.out.println(sb);
		System.out.println(Arrays.stream(rs.split(" ")).map(r->new StringBuilder(r).reverse()).collect(Collectors.joining(" ")));
		
		
		List<Integer> des = Arrays.asList(23,56,78,93,48);
		System.out.println(des.stream().filter(ev -> ev%2 == 0).sorted(Comparator.reverseOrder()).toList());

	}


}
