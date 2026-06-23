package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteTrainee {
  @Test
  public void deleteTrainee() {
	  Response r = RestAssured
			  .given()
			  .when()
			  .delete("http://localhost:3000/trainees/itaQ7qISs5w");
	  System.out.println("Status Code:"+r.getStatusCode());
	  Assert.assertEquals(r.getStatusCode(), 200);
	  r.prettyPrint();
	  System.out.println("Deleted Trainee Successfully");
	  
  }
}
