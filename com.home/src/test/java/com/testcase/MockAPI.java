package com.testcase;

import files.Payload;
import io.restassured.path.json.JsonPath;

public class MockAPI {
	public static void main(String[] args)
	{
		JsonPath js=new JsonPath(Payload.StringtoJsonconverter());
		int no_of_courses=js.getInt("courses.size()");
		System.out.print(no_of_courses);
		//print the title of your first course
		String titleoffirstcourse=js.getString("courses[0].title");
		System.out.print(titleoffirstcourse);
		//print all courses name with prices
		for(int i=0;i<no_of_courses;i++)
		{
			String coursename=js.get("courses["+i+"].title");
			System.out.println(coursename);
		}
		//sum of the all price is equal to total price
		int totalofcourseprice=0;
		for(int i=0;i<no_of_courses;i++)
		{
			totalofcourseprice+=js.getInt("courses["+i+"].price")*js.getInt("courses["+i+"].copies");
		}
		System.out.println(totalofcourseprice);
		int totalprice=js.getInt("dashboard.purchaseAmount");
		if(totalprice==totalofcourseprice ) System.out.println("yes same");
		else System.out.println("not same");
	}
}
