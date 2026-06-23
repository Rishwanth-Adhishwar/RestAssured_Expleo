package com.tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class HeadTraineeApi {
  @Test
  public void headerOfTrainee() {
	  Response r = RestAssured
			  .given()
			  .when()
			  .head("http://localhost:3000/trainees");
	  System.out.println("Status Code: "+r.getStatusCode());
	  System.out.println("Header: "+r.getHeader("Content-type"));
	  System.out.println("Body: "+r.getBody().asString());
	  
  }
}
