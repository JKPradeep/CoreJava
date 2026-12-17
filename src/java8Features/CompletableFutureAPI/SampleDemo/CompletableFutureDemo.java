package java8Features.CompletableFutureAPI.SampleDemo;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {

	public static void main(String[] args) {

		MethodsTest m = new MethodsTest();

//		m.m1();
//		
//		m.m2();
//		

		final CompletableFuture<List<Integer>> listOfM1 = CompletableFuture.supplyAsync(() -> m.m1());
		final CompletableFuture<List<Integer>> listOfM2 = CompletableFuture.supplyAsync(() -> m.m2());
		final CompletableFuture<Void> allCompleted = CompletableFuture.allOf(listOfM1, listOfM2);
		allCompleted.thenRun(() -> {

		});

	}

}
