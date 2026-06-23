package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateNewTrainee {
	@Test
	public void createTrainee() {

		Map<String, String> trainee = new HashMap<>();
		trainee.put("name", "Rishwanth");
		trainee.put("email", "rishwa2k@gmail.com");
		trainee.put("course", "SDET");
		trainee.put("status", "inactive");

		Response r = RestAssured.given().contentType(ContentType.JSON).body(trainee).when()
				.post("http://localhost:3000/trainees");
		System.out.println("Status Code: " + r.getStatusCode());
		Assert.assertEquals(r.getStatusCode(), 201);
		System.out.println("Created Trainee😊");

	}
}