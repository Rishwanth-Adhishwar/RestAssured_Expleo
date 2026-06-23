package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class LoginTest {
  @Test
  public void validLogin() {
	  Map<String,String> loginCredentials=new HashMap<>();
	  loginCredentials.put("username", "admin");
	  loginCredentials.put("password", "admin123");
	  Response r = RestAssured
			  .given()
			  .contentType(ContentType.JSON)
			  .body(loginCredentials)
			  .when()
			  .post("http://localhost:5000/login");
	  System.out.println("Status Code: "+r.getStatusCode());
	  System.out.println("Token: "+r.jsonPath().getString("token"));
	  Assert.assertEquals(r.getStatusCode(), 200);
	  Assert.assertEquals(r.jsonPath().getString("token"), "SDET_TOKEN_12345");
	  System.out.println("✅Login Successfull");
			  
  }
}
