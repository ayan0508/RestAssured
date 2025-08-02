package com.specbuilder5;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import com.serialization4.Location;
import com.serialization4.ResponseJson;


public class ModifiedSerializationMain {
	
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
	
	ResponseSpecification resc=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key","quick123").setContentType(ContentType.JSON).build();
	
	RequestSpecification res=given().spec(req).body(response);
	Response responseserver=res.when().post("/maps/api/place/add/json")
	.then().spec(resc).extract().response();
	
	String resString=responseserver.asString();
	System.out.print(resString);
	}
}
