package br.ce.wcaquino.tasks.apitest;

import org.apache.http.HttpStatus;
import org.hamcrest.CoreMatchers;
import org.junit.BeforeClass;
import org.junit.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TaskControllerAPITest {

	@BeforeClass
	public static void setup() {
		RestAssured.baseURI="http://localhost:8001/tasks-backend";
	}
	
	@Test
	public void testFindAll_ReturnsTasks() {
		RestAssured.given()
			.log().all()
		.when()
			.get("/todo")
		.then()
			.statusCode(HttpStatus.SC_OK)
		;
	}
	
	@Test
	public void testSave_TaskSuccessful() {
		RestAssured.given()
			.body("{\"task\":\"Test via API\", \"dueDate\":\"2025-10-11\"}")
			.contentType(ContentType.JSON)
		.when()
			.post("/todo")
		.then()
			.statusCode(HttpStatus.SC_CREATED)
		;
	}
	
	@Test
	public void testSave_PastDueDate_DoNotAddTask() {
		RestAssured.given()
			.body("{\"task\":\"Test via API\", \"dueDate\":\"2023-10-11\"}")
			.contentType(ContentType.JSON)
		.when()
			.post("/todo")
		.then()
			.body("message", CoreMatchers.is("Due date must not be in past"))
			.statusCode(HttpStatus.SC_BAD_REQUEST)
		;
	}
}


