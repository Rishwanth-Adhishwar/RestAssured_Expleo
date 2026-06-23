package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetData {

    @Test
    public void getData() {

        Response response = RestAssured
                .given()
                .when()
                .get("https://dummy.restapiexample.com/api/v1/employees");

        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.getStatusCode(), 200);

        String name = response.jsonPath().getString("data[0].employee_name");

        System.out.println("Employee Name: " + name);

        Assert.assertEquals(name, "Tiger Nixon");
    }
}