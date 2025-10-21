package stepDefinitions;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;

import com.aventstack.extentreports.Status;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utilities.MyExtentManager;
import utilities.MyRequestSpecifications;

import static io.restassured.RestAssured.given;

public class PetStoreAPISteps {
	
	//class level variables, objects
	Response response=null;
	MyExtentManager extentManager=new MyExtentManager();
	
	
	@Given("user triggers a GET request with PET ID {int}")
	public void usertriggersaGETrequestwithPETID(int petId) {
		
		extentManager.createTest("Search Pet by ID::");
		
		response = 
				given().spec(MyRequestSpecifications.myPetStoreCommonRequestSpecs())
				.when().get("/pet/"+petId)
				.then().log().all().extract().response();
		
		extentManager.testLog(Status.INFO, "Response received as : "+response.asPrettyString());
		
	}
	
	@When("user receives successful response code as {int}")
	public void userreceivessuccessfulresponsecode(int expectedStatusCode) {
		int actualStatusCode=response.getStatusCode();
		Assert.assertEquals(actualStatusCode, expectedStatusCode);
		
		extentManager.testLog(Status.PASS, "Status Code matched"+"\n+Actual Value = "+actualStatusCode+"\n+Expected Value = "+expectedStatusCode);
		
	}
	
	@Then("user validates the response headers")
	public void uservalidatestheresponseheaders() {
		String actualContentType=response.getHeader("Content-Type");
		String expectedContentType="application/json";
		Assert.assertEquals(actualContentType, expectedContentType);
		
		
	}
	
	@And("user validates the response body")
	public void usertheresponsebody() {
		
		String name=response.jsonPath().getString("name");
		
		JSONObject js=new JSONObject(response.asString());
		System.out.println(js.get("status"));
		
		
		JSONArray jsArray=js.getJSONArray("tags");
		name=jsArray.getJSONObject(0).getString("name");
		
	}
	
	
	@And("user generates extent report")
	public void usergeneratesextentreport() {
		extentManager.flush();
		
	}

}
