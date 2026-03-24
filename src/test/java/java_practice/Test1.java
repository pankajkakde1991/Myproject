package java_practice;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Test1{
	
	
	public void dbconn() throws SQLException {
		
		String dbUrl = null;
		Connection con = DriverManager.getConnection(dbUrl, "user", "pass");
		Statement stmt=con.createStatement();
		
		int id=1;

		ResultSet rs=stmt.executeQuery("SELECT sal FROM employee WHERE id="+id);

		while (rs.next()) {
		    Assert.assertEquals(rs.getString("name"), "Pankaj");
		    Assert.assertEquals(rs.getInt("amount"), 50000);
		}
		
		
	}
	
	@Test
	
	public void postrequest(){
		
		
		
		
		
		RestAssured.baseURI="https://jsonplaceholder.typicode.com";
		String request_body="""
				{
                  "title": "My New Post",
                  "body": "This is a sample post",
                  "userId": 1
                }
				""";
		String token="sdfghjk";
		Response response=given()
				.header("content-Type","application/json")
				.header("Authorization","bearer",token)
				.auth().basic("username", "pass")
				.body(request_body)
				.when()
				.post("/posts")
				.then()
				.log()
				.all()
				.extract().response();
		
		Assert.assertEquals(response.statusCode(), 201);
		Assert.assertEquals(response.jsonPath().getString("title"), "My New Post");
		Assert.assertEquals(response.jsonPath().getString("body"), "This is a sample post");
		Assert.assertEquals(response.jsonPath().getInt("userId"),1);
		
		
		
		
	}
	
}
	
	

	
	
	
	
	
	
		

		
		
		
		
		
		



