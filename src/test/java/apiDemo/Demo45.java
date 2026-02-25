package apiDemo;

public class Demo45 {
	
	//json..........convert.........java object--->Deserialization
	//javaobject......convert......json---->serialization

	public String name;
	public String id;
	public String phone;
	public String email;
	
	
	//2nd method using getter & setter method
	
	public void setName(String name) 
	{
	this.name=name;
     }
    public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		
		return name;
	}
	   
	   
	
}
