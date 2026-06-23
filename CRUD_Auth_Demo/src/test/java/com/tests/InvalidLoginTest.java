package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class InvalidLoginTest {
  @Test
  public void invalidLogin() {
	  Map<String,String> loginCredentials=new HashMap<>();
	  loginCredentials.put("username", "admin");
	  loginCredentials.put("password", "adn123");
	  Response r = RestAssured
			  .given()
			  .contentType(ContentType.JSON)
			  .body(loginCredentials)
			  .when()
			  .post("http://localhost:5000/login");
	  System.out.println("Status Code: "+r.getStatusCode());
	  Assert.assertEquals(r.getStatusCode(), 401);
	  System.out.println("Unauthorized [Invalid Login]");
  }
}
