package apiDemo;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.When;
import com.google.gson.JsonObject;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class JsonDataClass {
	
	
	@Test
	void m1() {
		
		JSONObject js= new JSONObject();
		js.put("name", "Ravi");
		js.put("email", "rk34@gmail.com");
		js.put("phone", "6868686868");
		
		RequestSpecification rs = RestAssured.given();
		              rs.baseUri("http://localhost:3000")
		                 .basePath("/users")
		                 .contentType(ContentType.JSON)
		                 .body(js.toString());
		                Response r = rs.when().post();
		                System.out.println(r.asPrettyString());
		                      ResponseBody rb = r.getBody();
		                      Demo45 d1 = rb.as(Demo45.class);
		                      System.out.println(d1.name);
		                      System.out.println(d1.email);
		                      System.out.println(d1.phone);
		                      System.out.println(d1.id);
		                      
	}

}
