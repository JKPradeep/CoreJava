package basics.InnerClass;

public class InnerClassTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Movie outerMovie = new Movie();
        outerMovie.movieName = "Spiderman";
        outerMovie.cost = 150;
        outerMovie.cast = "Pradeep";
        System.out.println(outerMovie);

        // Using the Movie class defined inside InnerClassTest
        class Movie {
            int cost;
            String movieName;

            @Override
            public String toString() {
                return "Movie [cost=" + cost + ", movieName=" + movieName + "]";
            }
        }

        Movie innerMovie = new Movie();
        innerMovie.movieName = "Hanuman";
        innerMovie.cost = 100;
        System.out.println(innerMovie);
    }	
}

class Movie {
	
	int cost;
	String movieName;
	String cast;

	@Override
	public String toString() {
		return "Movie [cost=" + cost + ", movieName=" + movieName + ", cast=" + cast + "]";
	}
}
