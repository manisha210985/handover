/*
 * Given an array of integers nums and an integer target, return indices of the two numbers 
 such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.

 

Example 1:

Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
Example 2:

Input: nums = [3,2,4], target = 6
Output: [1,2]
Example 3:

Input: nums = [3,3], target = 6
Output: [0,1]
*/
import static org.junit.Assert.*;

import org.junit.Test;

public class TwoSumTest {

	@Test
	public void test_example1() {
		
		int nums[]=new int[100000];
		nums[0]=2;
		nums[1]=7;
		nums[2]=11;
		nums[3]=15;
		
		int target=9;
		
		TwoSum twoSum = new TwoSum();
		int output[]=new int[2];
		output[0]=1;
		output[1]=2;
		
		assertEquals(output,twoSum.twoSum(nums,target));
		
	}
	
	@Test
	public void test_example2() {
		
		int nums[]=new int[100000];
		nums[0]=3;
		nums[1]=2;
		nums[2]=4;
		
		
		int target=6;
		
		TwoSum twoSum = new TwoSum();
		int output[]=new int[2];
		output[0]=1;
		output[1]=2;
		
		assertEquals(output,twoSum.twoSum(nums,target));
		
	}

}
