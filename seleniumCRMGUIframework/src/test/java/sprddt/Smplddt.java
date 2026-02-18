package sprddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class Smplddt {

	public static void main(String[] args) throws IOException   {
		// stp1: get the java representation object of the physical file
		FileInputStream fis = new FileInputStream("‪C:\\Users\\Sunil\\Desktop\\cmndtt.properties");
		
		//stp2: using properties class,load all the keys
		Properties pobj = new Properties();
		pobj.load(fis);
		
		//stp3: get the value based on key(case sensitve)
		System.out.println(pobj.getProperty("url "));
	}

}
