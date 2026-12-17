package java8Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map_Flatmap_Demo {

	public static void main(String[] args) {

		// Need distinct characters from all CollectionObjects using Map and FlatMap
				List<String> names = Arrays.asList("kasipradeep", "leelajalla", "kasipradeep");
		// ExpectedOutput: [k, a, s, i, p, r, d, e, l, j]

		// --------Map-----------
		List<String[]> dnames = names.stream().map(s -> s.split("")).distinct().collect(Collectors.toList());

//		names.stream() -> Stream<String>                           -->  [kasipradeep, leelajalla, kasipradeep]
//		names.stream().map(s -> s.split("")) -> Stream<String[]>   -->  [[k a s i p r a d e e p], [l e e l a j a l l a], [k a s i p r a d e e p]]

//		Array Creation -> A different Memory Allocated
//		distinct() ->  Object.equals(Object) -> ReferenceComparison 
		System.out.println(dnames); // [[Ljava.lang.String;@90f6bfd,[Ljava.lang.String;@47f6473,[Ljava.lang.String;@15975490]

		// ---------FlatMap-------
		List<String> distnames = names.stream().map(s -> s.split("")).flatMap(Arrays::stream).distinct()
				.collect(Collectors.toList());

//		names.stream() -> Stream<String>                          						-->  [kasipradeep, leelajalla, kasipradeep]
//		names.stream().map(s -> s.split("")) -> Stream<String[]>   						-->  [[k a s i p r a d e e p], [l e e l a j a l l a], [k a s i p r a d e e p]]
//		names.stream().map(s -> s.split("")).flatMap(Arrays::stream) -> Stream<String> 	-->  [ k a s i p r a d e e p l e e l a j a l l a k a s i p r a d e e p]
// 		String : String Pool Area in HeapMemory
		System.out.println(distnames); // [k, a, s, i, p, r, d, e, l, j]

	}

}
