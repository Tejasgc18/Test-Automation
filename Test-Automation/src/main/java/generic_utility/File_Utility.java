package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * @author Thejas G C
 */
public class File_Utility {
	
	/**
	 * This method is used to read data from property file
	 * @param key
	 * @return
	 * @throws IOException
	 */
public String getDataFromProperty(String key) throws IOException
{
FileInputStream fis=new FileInputStream("./src/test/resources/TestData/commondata.properties")	;

Properties prop=new Properties();

prop.load(fis);

return prop.getProperty(key);//return convert to string when we need to call Key just call method caller will decide which argument need to call
// what value we are giving everytime it will fetch same date to odd code that caller will decide which data should pick
}
}
