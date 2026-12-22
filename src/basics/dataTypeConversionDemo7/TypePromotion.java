package basics.dataTypeConversionDemo7;

// DataType WrapperClass and PrimitiveDatatypes
public class TypePromotion {

	public static void main(String[] args) {

		long a;

		Long b;

		a = 35;
		System.out.println(a); // int to long - Primitive - Promotion

//		b = 67;
//		System.out.println(b);  // int to Long - Promotion Not Possible

//		a = null;		// null cannot assign to Primitive
		a = 0;
		a = 0l;

		b = null;       // null can be assigned to Wrapper class of Primitive

		System.out.println(b);
		
//		a.toString();
		System.out.println(String.valueOf(a));
		b.toString();
	}

}
