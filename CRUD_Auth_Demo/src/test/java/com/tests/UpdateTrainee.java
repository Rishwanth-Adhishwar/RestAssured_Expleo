package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


/*	  "name": "Sneha Iyer",
      "email": "sneha.iyer@example.com",
      "course": "Selenium Automation",
      "status": "active",
*/
public class UpdateTrainee {
  @Test
  public void updateExistingTrainee() {
	  Map<String,String> update=new HashMap<>();
	  update.put("name", "Sneha Shetty");
	  update.put("name", "sneha.shetty@gmil.com");
	  update.put("course","Microsoft Essentials");
	  update.put("status", "inactive");
	  
	  Response r = RestAssured
			  .given()
			  .contentType(ContentType.JSON)
			  .body(update)
			  .when()
			  .put("http://localhost:3000/trainees/3");
	  System.out.println("Status Code: "+r.getStatusCode());
	  Assert.assertEquals(r.getStatusCode(), 200);
	  r.prettyPrint();
	  System.out.println("Updated Successfully");
	  
	  
	  
	  
  }
}
