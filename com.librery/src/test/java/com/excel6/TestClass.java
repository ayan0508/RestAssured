package com.excel6;

import java.io.IOException;
import java.util.ArrayList;

public class TestClass {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		DataDriven data=new DataDriven();
		ArrayList user_data=data.getdata("add user");
		System.out.println(user_data.get(0));
		System.out.println(user_data.get(1));
		System.out.println(user_data.get(2));
		System.out.println(user_data.get(3));
		
	}

}
