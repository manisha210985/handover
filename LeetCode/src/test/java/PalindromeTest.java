import static org.junit.Assert.*;

import org.junit.Test;

public class PalindromeTest {

	@Test
	public void test_121() {
		int x= 121;
		Palindrome palindrome= new Palindrome();
		assertEquals(true,palindrome.isPalindrome(x));
	}
	
	@Test
	public void test_minus121() {
		int x= -121;
		Palindrome palindrome= new Palindrome();
		assertEquals(false,palindrome.isPalindrome(x));
	}
	
	@Test
	public void test_121121() {
		int x= 121121;
		Palindrome palindrome= new Palindrome();
		assertEquals(true,palindrome.isPalindrome(x));
	}
	
	@Test
	public void test_10() {
		int x= 10;
		Palindrome palindrome= new Palindrome();
		assertEquals(false,palindrome.isPalindrome(x));
	}

}
