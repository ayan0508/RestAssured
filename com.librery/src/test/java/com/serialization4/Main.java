package com.serialization4;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;
public class Main {
	
	@Test()
	public void func()
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		List<String> type = Arrays.asList("shoe park", "shop");
		ResponseJson response=new ResponseJson();
		
		Location lc=new Location();
		lc.setlan(33.427362);
		lc.setlat(-38.383494);
		response.setLocation(lc);
		response.setAccuracy(39);
		response.setAddress("26 side layout");
		response.setPhone_number("(+91) 9776543342");
		response.setWebsite("www.google.com");
		response.setLanguage("English");
		response.setName("john sihna");
		response.setType(type);
		
		
		
		
		Response res=given().queryParam("key", "qaclick123").header("Content-Type", "application/json").body(response)
		.when().post("/maps/api/place/add/json").then()
		.assertThat().statusCode(200).extract().response();
		
		String resString=res.asString();
		System.out.print(resString);
		
	}
}
