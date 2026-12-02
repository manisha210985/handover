import static org.junit.Assert.*;

import org.junit.Test;

public class IntegerToRomanTest {

	@Test
	public void test_58() {
		IntegerToRoman intToRoman = new IntegerToRoman();
		int num = 58;
		assertEquals("LVIII",intToRoman.convert(num));
	}
	
	@Test
	public void test_1994() {
		IntegerToRoman intToRoman = new IntegerToRoman();
		int num = 1994;
		assertEquals("MCMXCIV",intToRoman.convert(num));
	}

}
