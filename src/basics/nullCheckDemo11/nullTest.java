package basics.nullCheckDemo11;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class nullTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> ls1 = new ArrayList<String>();

		System.out.println(ls1); // []
		System.out.println(Objects.nonNull(ls1)); // true
		System.out.println(ls1.isEmpty()); // true
		System.out.println(ls1.size()); // 0

		System.out.println("--------------");

		List<String> ls2 = null;
		System.out.println(ls2); // null
		System.out.println(Objects.nonNull(ls2)); // false
//		System.out.println(ls2.isEmpty()); // java.lang.NullPointerException
//		System.out.println(ls2.size()); // java.lang.NullPointerException

	}

}
