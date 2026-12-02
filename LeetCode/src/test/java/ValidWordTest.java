import static org.junit.Assert.*;

import org.junit.Test;

public class ValidWordTest {

	/*
	 * Tests for - It contains a minimum of 3 characters.
	 */
	@Test
	public void test_minimum_of_3_characters_abc() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.minThreeCharactersCheck("abc");
		
		assertEquals(true, isValid);
		
	}
	
	@Test
	public void test_minimum_of_3_characters_ab() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.minThreeCharactersCheck("ab");
		
		assertEquals(false, isValid);
		
	}
	
	/*Tests for - It contains only digits (0-9), and English letters (uppercase and lowercase).
	 * 
	 */
	
	@Test
	public void test_contains_only_digits_and_letters_234() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.onlyDigitsCheck("234");
		
		assertEquals(true, isValid);
		
	}
	
	@Test
	public void test_does_not_contain_only_digits_and_letters() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.onlyDigitsCheck("234%");
		
		assertEquals(false, isValid);
		
	}
	
	/*
	 * Tests for - It includes at least one vowel.
	 */
	
	@Test
	public void test_contains_at_least_one_vowel_abc() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.containsAtLeastOneVowel("abc");
		
		assertEquals(true, isValid);
		
	}
	
	@Test
	public void test_does_not_contain_at_least_one_vowel_bc() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.containsAtLeastOneVowel("bc");
		
		assertEquals(false, isValid);
		
	}
	
	/*
	 * Tests for - It includes at least one consonant.
	 */
	
	@Test
	public void test_contains_at_least_one_consonant_bc() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.containsAtLeastOneConsonant("bc");
		
		assertEquals(true, isValid);
		
	}
	
	@Test
	public void test_does_not_contain_at_least_one_consonant_ae() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.containsAtLeastOneConsonant("ae");
		
		assertEquals(false, isValid);
		
	}
	
	/*
	 * Tests for - Return true if word is valid, otherwise, return false.
	 */
	
	@Test
	public void test_return_true_if_word_is_valid_234Adas() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.checkIfWordIsValid("234Adas");
		
		assertEquals(true, isValid);
		
	}
	
	@Test
	public void test_return_false_if_word_is_invalid_b3() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.checkIfWordIsValid("b3");
		
		assertEquals(false, isValid);
		
	}
	
	@Test
	public void test_return_false_if_word_is_invalid_a3$e() {
		
		ValidWord validWord = new ValidWord();
		
		boolean isValid = validWord.checkIfWordIsValid("a3$e");
		
		assertEquals(false, isValid);
		
	}
}
