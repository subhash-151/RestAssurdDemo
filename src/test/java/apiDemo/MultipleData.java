package apiDemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;





public class MultipleData {
	
	@Test
	public void createUser() {
		
		Map m1= new HashMap();
	    m1.put("name", "ganga");
	    m1.put("email","ganga@gmail.com");
	    m1.put("phone", "9847979798");
	    
	    
	    Map m2= new HashMap();
	    m2.put("name", "pratibha");
	    m2.put("email","pratibha@gmail.com");
	    m2.put("phone", "66879987897");
	    
	    
	  List list = new ArrayList();
	  list.add(m1);
	  list.add(m2);
	  
	  
	 RequestSpecification rs = RestAssured.given();
	                       rs.baseUri("http://localhost:3000")
	                         .basePath("/products")
	                         .queryParam("name", "mobile")
	                         //.body(list)
	                        //.contentType(ContentType.JSON)
	                         .accept(ContentType.JSON)
	                         .when().get()
	                         .then().log().all();
	    
	    
	    
		
	}
	
	
	

}
