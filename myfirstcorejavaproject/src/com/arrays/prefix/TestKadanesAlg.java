package com.arrays.prefix;

public class TestKadanesAlg {

	public static void main(String[] args) {
		int nums[] = { 1, 2, -3, 4, 5 };
		System.out.println(maxSubArray(nums));
	}

	private static int maxSubArray(int[] nums) {
		int maxSum = nums[0];// 1 3 6
		int currentSum = nums[0];// 1 3 6 2
		for (int i = 1; i < nums.length; i++) {
			currentSum = Math.max(nums[i], currentSum + nums[i]);// 3,6
			maxSum = Math.max(maxSum, currentSum);// 1,3
		}
		return maxSum;
	}
}
