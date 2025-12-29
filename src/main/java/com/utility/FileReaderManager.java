package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class FileReaderManager {

	private static FileInputStream fis;
	private static Properties property;
	
	
	public static void setUpProperty() {
		try {
			File file = new File("B:\\WorkSpace For Eclipse\\OrangeHRMProject\\src\\main\\resources\\property\\TestData.properties");
			fis = new FileInputStream(file);
			property = new Properties();
			property.load(fis);		
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static String getDataProperty(String keydata) {
		setUpProperty();
		String value = property.getProperty(keydata);
		return value;
		
	}
	
	// For Verification Purpose
		public static void main(String[] args) {
			String data = getDataProperty("url");
			System.out.println(data);
		}
	
	
}
