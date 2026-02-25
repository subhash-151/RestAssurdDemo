package apiDemo;

import org.testng.annotations.Test;
import com.google.gson.JsonObject;

import org.apache.commons.io.filefilter.FalseFileFilter;
import org.json.JSONObject;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;



public class CurdOperation {
	
	//create data---->body(data)-----formate//json/xml/text
		//formate means-content type
		//given()--------data(body)......content-type
		//when()........post()
		//then........log().all();
		//jsonObject class
	@Test(enabled = false)
	public void createUser()
	{
		JSONObject js = new JSONObject();
		js.put("name", "vatika");
		js.put("email", "vatika34@gmail.com");
		js.put("phone", "259834774445");
		RestAssured.baseURI="http://localhost:3000";
		RestAssured.basePath="/users";
		RestAssured
        .given()
            .contentType(ContentType.JSON)
            .body(js.toString())
        .when()
            .post()
        .then()
            .log().all();
}
	
	@Test(enabled = false)
	public void updateuser()
	{
		JSONObject js = new JSONObject();
		js.put("name", "sonam");
		js.put("email", "sonam34@gmail.com");
		js.put("phone", "2598347744456");
		RestAssured.baseURI="http://localhost:3000";
		RestAssured.basePath="/users/7";
		RestAssured
        .given()
            .contentType(ContentType.JSON)
            .body(js.toString())
        .when()
            .put()
        .then()
            .log().all();
}
	@Test(enabled = false)
	public void partialupdateuser()
	{
		JSONObject js = new JSONObject();
		//js.put("name", "sonam");
		js.put("email", "sm34@gmail.com");
		//js.put("phone", "2598347744456");
		RestAssured.baseURI="http://localhost:3000";
		RestAssured.basePath="/users/7";
		RestAssured
        .given()
            .contentType(ContentType.JSON)
            .body(js.toString())
        .when()
            .patch()
        .then()
            .log().all();
}
	@Test(enabled = false)
	public void deleteuser() {
		
		RestAssured.baseURI="http://localhost:3000";
		RestAssured.basePath="/user/7";
		RestAssured
		.when().delete()
		.then().log().all();
	}
	
	
	@Test
	public void getUser() 
	//get Data
	
	{
		Response r = RestAssured.get(" http://localhost:3000/users");
		System.out.println(r.body().asPrettyString());
	}
	
	
	

}
