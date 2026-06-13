package tests;
import utils.excelReader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
public class dataDrivenTest extends baseTest {

	@DataProvider(name = "excelStudents")
		public Object[][] excelStudents() {
		return excelReader.readExcelFIle("testData/DDT.xlsx", "studentData");
	}
	
	@Test(dataProvider = "excelStudents")
	public void addNewStudent(String id, String name, String department) {
		 java.util.Map<String, Object> body = new java.util.HashMap<>();
	        body.put("name", name);
	        body.put("job",  department);
	        
	       String CreatedId = given().spec(requestSpec).body(body).when().post("/api/users").then().spec(createdSpec).body("name", equalTo(name))
	    		   .extract().path("id");
	       
	       System.out.println("Enrolled from excel- " + name + " in " + department + " with id: "+ CreatedId);
	}
}
