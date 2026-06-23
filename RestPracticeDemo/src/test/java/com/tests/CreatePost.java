package com.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreatePost {

    @Test
    public void createPost() {

        Map<String, String> payload = new HashMap<>();

        payload.put("employee_name", "Rishwanth");
        payload.put("employee_salary", "24800");
        payload.put("employee_age", "22");
        payload.put("profile_image", "");

        Response r = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body(payload)
                .when()
                    .post("https://dummy.restapiexample.com/api/v1/create");

        System.out.println("Status Code: " + r.getStatusCode());
        System.out.println(r.asPrettyString());

        Assert.assertEquals(r.getStatusCode(), 200);

        String name = r.jsonPath().getString("data.employee_name");

        System.out.println("Employee Name: " + name);

        Assert.assertEquals(name, "Rishwanth");
    }
}