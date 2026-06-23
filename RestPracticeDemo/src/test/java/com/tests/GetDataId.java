package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetDataId {
  @Test
  public void getDataId() {
	  
	  Response response=RestAssured
			  .given()
			  .pathParam("id", 1)
			  .when().get("https://dummy.restapiexample.com/api/v1/employee/{id}");
	  System.out.println("Status Code: "+response.getStatusCode());
	  response.asPrettyString();
	  Assert.assertEquals(response.jsonPath().getString("data.employee_name"),"Tiger Nixon");
  }
}
