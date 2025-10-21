package utilities;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class MyRequestSpecifications {
	
	private static RequestSpecification requestSpec;
	
	public static RequestSpecification myPetStoreCommonRequestSpecs() {
		return requestSpec = new RequestSpecBuilder()
				.setBaseUri("https://petstore.swagger.io/v2")
				.setRelaxedHTTPSValidation()
				.addHeader("key","special-key")
				.addHeader("Accept","application/json")
				.build();
				
	}
	

}
