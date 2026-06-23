package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetInvalidTrainee {
  @Test
  public void getInvalidTrainee() {
	  Response r = RestAssured
			  .given()
			  .pathParam("id", 22)
			  .when()
			  .get("http://localhost:3000/trainees/{id}");
	  System.out.println("Status Code: "+r.getStatusCode());
	  Assert.assertEquals(r.getStatusCode(), 404);
	  System.out.println("Invalid Trainee !");
	  
  }
}
