import static org.junit.Assert.*;

import org.junit.Test;

public class ValidParenthesesTest {

	@Test
	public void test_round_brackets() {
		ValidParentheses validParentheses = new ValidParentheses();
		String roundBrackets="()";
		
		assertEquals(true,validParentheses.isValid(roundBrackets));
	}
	
	@Test
	public void test_round_square_curly_brackets() {
		ValidParentheses validParentheses = new ValidParentheses();
		String roundSqaureCurlyBrackets="()[]{}";
		
		assertEquals(true,validParentheses.isValid(roundSqaureCurlyBrackets));
	}

}
