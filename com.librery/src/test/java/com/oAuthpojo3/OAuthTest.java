package com.oAuthpojo3;

import org.testng.annotations.Test;

import com.pojo3.GetCourse;
import com.pojo3.WebAutomation;

import static io.restassured.RestAssured.*;

import java.util.List;



import io.restassured.path.json.JsonPath;
public class OAuthTest {

	@Test
	public void oauthres()
	{
		
		String response = given()
			    .formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
			    .formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
			    .formParams("grant_type", "client_credentials")
			    .formParams("scope", "trust")
			    .when().log().all()
			    .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
			    .asString();
	
			System.out.println(response);
	
			// Extract access token from JSON response
			JsonPath jsonPath = new JsonPath(response);
			String accessToken = jsonPath.getString("access_token");
			System.out.println("Hi ayan this is your token "+accessToken);
			
			GetCourse gc=given().queryParam("access_token", accessToken).when().log().all().
					get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
			System.out.println(gc.getLinkedIn());
			
			//how to grab the array webAutomation course
			int n=gc.getCourses().getWa().size();
			List<WebAutomation> li_au=gc.getCourses().getWa();
			int sum_of_coursePrice=0;
			for(int i=0;i<n;i++)
			{
				sum_of_coursePrice+=li_au.get(i).getPrice();
				System.out.println(li_au.get(i).getCourseTitle());
			}
			System.out.println(sum_of_coursePrice);
	}
	
}
