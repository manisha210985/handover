import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
	
	
	
	
	

	public static void main(String[] args) {


	}

	public int getIntegerValue(String romanValue) {
		
		Map<Character, Integer> symbolValue = new HashMap<>();
		
		symbolValue.put('I', 1);
		symbolValue.put('V', 5);
		symbolValue.put('X', 10);
		symbolValue.put('L', 50);
		symbolValue.put('C', 100);
		symbolValue.put('D', 500);
		symbolValue.put('M', 1000);
		
		char[] charArrayofRomans=getCharArray(romanValue);
		int[] integerArray = new int[charArrayofRomans.length];
		
		for(int i=0; i<charArrayofRomans.length; i++) {
			integerArray[i]=symbolValue.get(charArrayofRomans[i]);
			
		}
		
		int sum=integerArray[integerArray.length-1];
		
		for(int i=integerArray.length-2; i>-1; i--) {
			if(integerArray[i]<integerArray[i+1]) {
				integerArray[i]=-integerArray[i];
				
			}
			sum=sum+integerArray[i];
		}
		
		return sum;
	}

	public char[] getCharArray(String romanValue) {
		// TODO Auto-generated method stub
		return romanValue.toCharArray();
	}

}
