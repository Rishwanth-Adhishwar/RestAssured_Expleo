package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetTrainee {
  @Test
  public void getTrainee() {
	  
	  Response r = RestAssured
			  .given()
			  .pathParam("id", 2)
			  .when()
			  .get("http://localhost:3000/trainees/{id}");
	  System.out.println("Get Status Code: "+r.getStatusCode());
	  Assert.assertEquals(r.getStatusCode(), 200);
	  String course =r.jsonPath().getString("course");
	  Assert.assertEquals(course, "Manual Testing");
	  r.prettyPrint();
	  System.out.println("Got Trainee Details");
	  
	  
  }
}
