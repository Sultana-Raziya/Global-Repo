package GenericUtility;

import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {		
		Random random = new Random();
		int randomint =  random.nextInt(5000);
		return randomint;
			
	}

}
