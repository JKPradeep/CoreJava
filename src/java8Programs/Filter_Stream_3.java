package java8Programs;

import java.util.Arrays;
import java.util.List;

//Given the list of integers, find the first element of the list using�Stream�function
public class Filter_Stream_3 {

	public static void main(String[] args) {

		List<Integer> lst = Arrays.asList(23, 154, 565, 1267, 88, 12, 90, 987);

		lst.stream().findFirst().ifPresent(System.out::println);
		
		lst.stream().findFirst().ifPresentOrElse(System.out::println, () -> {
            try {
                throw new Exception("No element");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
	}

}
