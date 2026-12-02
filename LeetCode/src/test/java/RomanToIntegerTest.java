import static org.junit.Assert.*;

import org.junit.Test;

public class RomanToIntegerTest {

	@Test
	public void test_III() {
		RomanToInteger rti = new RomanToInteger();
		String romanValue="III";
		int intValue=3;
		assertEquals(intValue,rti.getIntegerValue(romanValue));
	}
	
	@Test
	public void test_LVIII() {
		RomanToInteger rti = new RomanToInteger();
		String romanValue="LVIII";
		int intValue=58;
		assertEquals(intValue,rti.getIntegerValue(romanValue));
	}

}
