package com.home1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class LibreryAPI {
	
	@Test(dataProvider="bookdata")
	public void addBook(String isbn,String asile)
	{
		RestAssured.baseURI="http://216.10.245.166";
		String response=given().header("Content-Type","application/json")
	//	.body(Payload.addBookRef())
			.body(Payload.addBookRefwithrg(isbn,asile))
		.when().post("Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		JsonPath resJson=StringtoJson.S2J(response);
		String id=resJson.get("ID");
		System.out.println(id);
	}
	
	@DataProvider(name="bookdata")
	public Object[][] listbook()
	{
		return new Object[][] {{"anbc","8912"},{"wefs","6723"},{"ioyg","9078"},{"ovch","7435"}};
	}
}
