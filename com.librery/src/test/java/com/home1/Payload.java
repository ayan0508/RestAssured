package com.home1;

public class Payload {

	public static String addBookRef()
	{
		String reqload="{\r\n"
				+ "\"name\":\"Learn java\",\r\n"
				+ "\"isbn\":\"b2c0d\",\r\n"
				+ "\"aisle\":\"2327\",\r\n"
				+ "\"author\":\"John Tai\"\r\n"
				+ "}";
		return reqload;
	}
	
	public static String addBookRefwithrg(String isbn, String asile)
	{
		String reqload="{\r\n"
				+ "\"name\":\"Learn java\",\r\n"
				+ "\"isbn\":\""+isbn+"\",\r\n"
				+ "\"aisle\":\""+asile+"\",\r\n"
				+ "\"author\":\"John Tai\"\r\n"
				+ "}";
		return reqload;
	}
	
}
