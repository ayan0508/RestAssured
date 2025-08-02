package com.home1;

import io.restassured.path.json.JsonPath;

public class StringtoJson {

	public static JsonPath S2J(String res )
	{
		JsonPath js=new JsonPath(res);
		return js;
	}
	
}
