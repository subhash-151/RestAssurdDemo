package apiDemo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.sun.mail.handlers.message_rfc822;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RequestSp {
	
	@Test(enabled = false)
  void demoRequest() 
  {
	  Map  m1= new HashMap();
	  m1.put("name", "Nitin");
	  m1.put("email", "nitin@gmail.com");
      m1.put("phone", "98379479");
	  
	  RequestSpecification rs = RestAssured.given();
	  rs.baseUri("http://localhost:3000")
	    .basePath("/users")
	    .body(m1)
	    .contentType(ContentType.JSON)
	    .accept(ContentType.JSON)
	    .when().post()
	    .then().log().all();
	  
  }
	@Test
	public void sourceCreaterequest() {
		
		String s1="{\r\n"
				+ "	\"id\":0,\r\n"
				+ "	\"category\":\r\n"
				+ "	{\r\n"
				+ "		\r\n"
				+ "		\"id\":0,\r\n"
				+ "		\"name\":\"string\"\r\n"
				+ "	},\r\n"
				+ "	\"name\":\"doggie\",\r\n"
				+ "	\"photourls\":[\"string\"],\r\n"
				+ "	\"tags\":\r\n"
				+ "	[\r\n"
				+ "		\r\n"
				+ "		{\r\n"
				+ "			\r\n"
				+ "			\"id\":0,\r\n"
				+ "			\"name\":\"string\"\r\n"
				+ "		}\r\n"
				+ "	],\r\n"
				+ "	\"status\":\"available\"\r\n"
				+ "	\r\n"
				+ "	\r\n"
				+ "	\r\n"
				+ "}";
		
		RequestSpecification rs1 = RestAssured.given();
		                     rs1.baseUri("https://petstore.swagger.io")
		                     .basePath("/v2/pet")
		                     .body(s1)
		                     .contentType(ContentType.JSON)//send
		                     .accept(ContentType.XML)//receive
		                     .when().post()
		                     .then().log().all();
	}
	
}
