package generic_utility;

import java.time.LocalDateTime;
import java.util.Random;

public class Java_Utility {
/**
 * to read systemDate & Time
 * @return
 */
	public String getSystemDate()
	{
		return LocalDateTime.now().toString().replace(":", "-");
	}
	
	public int getRandomnumber()
	{
		Random ran=new Random();
		return ran.nextInt(1000);
	}
}
