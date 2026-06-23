package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PartialUpdate {
  @Test
  public void updateSpecificData() {
	  Map<String,String> update=new HashMap<>();
	  update.put("course","AI Essentials");
	  Response r = RestAssured
			  .given()
			  .contentType(ContentType.JSON)
			  .body(update)
			  .when()
			  .patch("http://localhost:3000/trainees/3");
	  System.out.println("Status Code: "+r.getStatusCode());
	  Assert.assertEquals(r.getStatusCode(), 200);
	  r.prettyPrint();
	  System.out.println(" Partial Updated Successfully");
  }
}
