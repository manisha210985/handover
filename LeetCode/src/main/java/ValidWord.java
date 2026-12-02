/*
 * A word is considered valid if:

It contains a minimum of 3 characters.
It contains only digits (0-9), and English letters (uppercase and lowercase).
It includes at least one vowel.
It includes at least one consonant.
You are given a string word.

Return true if word is valid, otherwise, return false.

Notes:

'a', 'e', 'i', 'o', 'u', and their uppercases are vowels.
A consonant is an English letter that is not a vowel.
 

Example 1:

Input: word = "234Adas"

Output: true

Explanation:

This word satisfies the conditions.

Example 2:

Input: word = "b3"

Output: false

Explanation:

The length of this word is fewer than 3, and does not have a vowel.

Example 3:

Input: word = "a3$e"

Output: false

Explanation:

This word contains a '$' character and does not have a consonant.
 */
public class ValidWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public boolean minThreeCharactersCheck(String string) {
		if(string.chars().count()>=3) {
		return true;
		}
		else {return false;}
	}

	public boolean onlyDigitsCheck(String string) {
		if(string.chars().anyMatch(ch -> !Character.isLetterOrDigit(ch))) {
		return false;
		}
		
		else {return true;}
	}

	public boolean containsAtLeastOneVowel(String string) {
		return string.toLowerCase().chars()
                .anyMatch(ch -> "aeiou".indexOf(ch) >= 0);
		
	}

	public boolean containsAtLeastOneConsonant(String string) {
		return string.toLowerCase().chars()
                .anyMatch(ch -> "bcdfghjklmnpqrstvwxyz".indexOf(ch) >= 0);
	}

	public boolean checkIfWordIsValid(String string) {
		if(minThreeCharactersCheck(string)&&onlyDigitsCheck(string)&&containsAtLeastOneVowel(string)&&containsAtLeastOneConsonant(string)) {
		return true;
		}
		else {return false;}
	}

}
