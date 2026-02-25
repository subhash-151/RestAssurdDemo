package apiDemo;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DeselizationData {
	
	
      @Test	
	  void m2() {
		  
    	  String s1="{\r\n"
    	  		+ "    \"phone\": \"6868686868\",\r\n"
    	  		+ "    \"name\": \"Ravi\",\r\n"
    	  		+ "    \"email\": \"rk34@gmail.com\",\r\n"
    	  		+ "    \"id\": 18\r\n"
    	  		+ "}";
    	  
    	  ObjectMapper ob= new ObjectMapper();
    	  try {
			Demo45 d1 = ob.readValue(s1, Demo45.class);
			System.out.println(d1.getEmail());
			System.out.println(d1.getId());
			System.out.println(d1.getName());
			System.out.println(d1.getPhone());
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		  
	  }

}
