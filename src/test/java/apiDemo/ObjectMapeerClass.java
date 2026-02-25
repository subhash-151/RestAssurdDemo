package apiDemo;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class ObjectMapeerClass {
	
	@Test
	public void postrequest() {
		
		ObjectMapper om= new ObjectMapper();
		ObjectNode on = om.createObjectNode();
		         on.put("firsr_name", "Ravi");
		         on.put("last_name", "kumar");
		         on.put("age", "27");
		         
		         
		         ObjectNode on1 = om.createObjectNode();
		         on1.put("bachelor", "BCA");
		         on1.put("master", "MCA");
		         
		         on.set("Degree", on1);
		         
		         String f = on.get("last_name").asText();
		           int f1  =  on.get("age").intValue();
		           String s2 = on.get("degree").get("master").asText();
		         System.out.println(f);
		         System.out.println(f1);
		         System.out.println(s2);
		         
		         try {
					String s1 = om.writerWithDefaultPrettyPrinter().writeValueAsString(on);
					System.out.println(s1);
				} catch (JsonProcessingException e) {
					
					e.printStackTrace();
				}
		         
		
	}

}
