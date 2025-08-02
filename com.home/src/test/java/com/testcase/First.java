package com.testcase;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.Payload;
public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String res=given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(Payload.Addplace()).when().post("maps/api/place/add/json")
		.then().assertThat()
		.statusCode(200).body("scope", equalTo("APP"))
		.header("server","Apache/2.4.52 (Ubuntu)").extract().response().asString();	
	
		JsonPath js=new JsonPath(res);
		String placeID=js.getString("place_id");
		System.out.print(placeID);
	
		//get request 
		given().log().all().queryParam("place_id",placeID).queryParam("key", "qaclick123")
		.when().get("maps/api/place/get/json").then().assertThat().statusCode(200).log().all();
	}
	

}
