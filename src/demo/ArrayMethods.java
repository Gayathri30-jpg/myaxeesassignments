package demo;

import java.util.Arrays;

public class ArrayMethods {
	public static void main(String[] args) {

		int scores[] = { 56, 100, 44, 67, 87 };
		Arrays.sort(scores);
		System.out.println(Arrays.toString(scores));

		int index = Arrays.binarySearch(scores, 100);
		System.out.println(index);

		int numbers[] = new int[4];
		numbers[0] = 89;
		numbers[1] = 94;
		numbers[2] = 100;
		numbers[3] = 50;
		// numbers[4] = 60;

		System.out.println(Arrays.equals(scores, numbers));
		int[] Range = Arrays.copyOfRange(scores, 1, 3);
		System.out.println(Arrays.toString(Range));
		Arrays.fill(scores, 5);
		System.out.println(Arrays.toString(scores));
		int sum = Arrays.stream(numbers).sum();
		System.out.println(sum);

		int[][] a = { { 1, 2 }, { 3, 4 } };
		int[][] b = { { 1, 2 }, { 3, 4 } };
		System.out.println(Arrays.deepEquals(a, b));

	}

}
