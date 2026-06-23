package com.tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class OptionsTraineeApi {
  @Test
  public void verifyOptions() {
	  Response r = RestAssured
			  .given()
			  .when()
			  .options("http://localhost:3000/trainees");
	  System.out.println("Status Code: "+r.getStatusCode());
	  System.out.println("Header: "+r.getHeaders());
  }
}
