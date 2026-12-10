package com.arrays.twopointers;

public class SlidingWindow {

	public static void main(String[] args) {

		int[] users = { 100, 48, 82, 57, 34, 112, 65 };
		int days = 3;// window size
		int windowSum = 0;
		int avg = 0;

		// first three days sum
		for (int i = 0; i < days; i++) {
			windowSum = windowSum + users[i];
		}

		System.out.println("First days Sum " + windowSum);
		avg = windowSum / days;

		for (int i = 1; i <= users.length - days; i++) {

			// Remove previous element
			windowSum = windowSum - users[i - 1];

			// Add next element
			windowSum = windowSum + users[i + days - 1];

			avg = windowSum / days;

			System.out.println("Window Sum: " + windowSum + " Average: " + avg);

		}

	}

}
