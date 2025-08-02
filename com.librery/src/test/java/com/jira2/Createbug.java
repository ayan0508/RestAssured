package com.jira2;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Createbug {

	
	@Test
	public void createBug()
	{
		RestAssured.baseURI="https://ayanbanerjee921.atlassian.net/";
		String res=given().header("Content-Type","application/json")
		.header("Authorization","Basic YXlhbmJhbmVyamVlOTIxQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjAta3dQVS1uQlJ5ZWJScmNpVnI5TGVyMjE4d1FKUFJCMDZYUmRGZkh5QkZEMGp4aDFQTHA0VUtYMjdpdFpBRnBRREpVckVwQWg3QU9MamdCNmwzM2tKZktqVHlfcVZkZExrcVdIRFdGYkx4NE1RdUlodl8wblA5dnNOR3F2ZVgxUTVvY045NDAySkdiWl9BaWhycExWdXFXOERKeW5qVHNJbEJzeXBEYVRpVzA9RUFCRDc3OTg==")
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"DP\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"list item in navbar is not working\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}\r\n"
				+ "").when().post("rest/api/3/issue").then().log().all().assertThat().statusCode(201).contentType("application/json").extract().response().asString();
				JsonPath js = new JsonPath(res);		 
				String issueId = js.getString("id");		 
				System.out.println(issueId);
				
				given().pathParam("key", issueId).header("X-Atlassian-Token","no-check").header("Authorization","Basic YXlhbmJhbmVyamVlOTIxQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjAta3dQVS1uQlJ5ZWJScmNpVnI5TGVyMjE4d1FKUFJCMDZYUmRGZkh5QkZEMGp4aDFQTHA0VUtYMjdpdFpBRnBRREpVckVwQWg3QU9MamdCNmwzM2tKZktqVHlfcVZkZExrcVdIRFdGYkx4NE1RdUlodl8wblA5dnNOR3F2ZVgxUTVvY045NDAySkdiWl9BaWhycExWdXFXOERKeW5qVHNJbEJzeXBEYVRpVzA9RUFCRDc3OTg==")
				.multiPart("file", new File("E:/Downloadfolder/background/1aed49f4-1241-4fdb-893e-2dbae6527426.png")).post("rest/api/3/issue/{key}/attachments").then().log().all().assertThat().statusCode(200);
	}
}
