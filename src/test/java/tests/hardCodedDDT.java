package tests;
import org.testng.annotations.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class hardCodedDDT extends baseTest {

	@DataProvider(name = "hardCodedStudents")
	public Object[][] hardcodedStudents(){
		return new Object[][] {
			 { 1, "George"  },
	            { 2, "Janet"   },
	            { 3, "Emma"    },
	            { 4, "Eve"     },
	            { 5, "Charles" }
		};
	}
	
	@Test(dataProvider = "hardCodedStudents")
	public void validateStudentsExists(int id, String first_name) {
		given().spec(requestSpec).pathParam("id",id).when().get("/api/users/{id}").then().spec(responseSpec).body("data.id", equalTo(id)).
		body("data.first_name", equalTo(first_name));
		System.out.println("🎓 Student validated —" + first_name + " (ID: " + id + ")");
	}
	
	   @DataProvider(name = "newStudents")
	    public Object[][] newStudents() {
	        return new Object[][] {
	            { "Shankha", "SDET"        },
	            { "Neo",     "The One"     },
	            { "Trinity", "Operations"  }
	        };
	    }
	   
	   // runs 3 times — creates each student
	    @Test(dataProvider = "newStudents")
	    
	    public void createStudent(String name, String department) {
	    	java.util.Map<String, Object> body = new HashMap<>();
	    	body.put("name", name);
	    	body.put("job", department);
	    	
	    	String id = given().spec(requestSpec).body(body).when().post("/api/users").then().spec(createdSpec).
	    	body("name", equalTo(name)).body("job", equalTo(department)).extract().path("id");
	    	System.out.println("Enrolled - " + name +" in " +department + " with ID: " + id);
	    	
	    	
	    }
	

}