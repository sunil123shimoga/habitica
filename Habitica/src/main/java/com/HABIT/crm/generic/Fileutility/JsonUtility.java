package com.HABIT.crm.generic.Fileutility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	
	public String getDtaFromJsonFile(String key) throws Throwable, ParseException {
		FileReader fileR =new FileReader("./configAppData/appcommondata.json");
	    JSONParser parser = new JSONParser();
	    Object obj= parser.parse(fileR);
	    JSONObject map = (JSONObject)obj;
	    String data = (String) map.get(key);
        return data;
	}

}
