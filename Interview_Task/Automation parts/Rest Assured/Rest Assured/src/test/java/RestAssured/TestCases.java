package RestAssured;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;
import static io.restassured.matcher.RestAssuredMatchers.* ;
import static org.hamcrest.Matchers.*;
public class TestCases {

    @Test
    public void testcaseCatFacts() {
        given().baseUri("https://catfact.ninja")
                .when().get("/fact")
                .then().log().all()
                .statusCode(200)
                .body("fact", not(isEmptyString()));
    }

    @Test
    public void testcastAgify() {
        given().baseUri("https://api.agify.io")
                .queryParam("name", "meelad")
        .when().get()
        .then().log().all()
                .statusCode(200)
                .body("name", equalTo("meelad"))
                .body("age", greaterThanOrEqualTo(0));
    }

    @Test
    public void testcaseGenderize() {
        given()
                .baseUri("https://api.genderize.io")
        .when().get("?name=luc")
        .then().log().all()
                .statusCode(200)
                .body("count", greaterThan(0))
                .body("gender", equalTo("male"))
                .body("probability", lessThanOrEqualTo(1.0f))
                .body("probability", greaterThanOrEqualTo(0.0f));

    }
    @Test
    public void testcaseDogs() {
        given().baseUri("https://dog.ceo/api")
        .when().get("/breeds/image/random")
        .then().log().all()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", notNullValue())
                .body("message", containsString("https://"));
    }
    @Test
    public void testcaseNationalize() {
        given()
                .baseUri("https://api.nationalize.io")
                .queryParam("name", "nathaniel")
        .when().get()
        .then().log().all()
                .statusCode(200)
                .body("name", equalTo("nathaniel"))
                .body("country", notNullValue())
                .body("country.size()", greaterThan(0))
                .body("country[0].country_id", notNullValue())
                .body("country[0].probability", greaterThanOrEqualTo(0.0f))
                .body("country[0].probability", lessThanOrEqualTo(1.0f));
    }

    }
