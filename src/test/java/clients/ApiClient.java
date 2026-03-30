package clients;

import static io.restassured.RestAssured.given;

import domain.Constants;
import domain.objects.RegisterPostRequest;
import io.restassured.response.Response;
import net.datafaker.Faker;

public class ApiClient {
  private final String registerEndpoint = "/register";
  private Faker faker = new Faker();

  public Response createUser() {
    String password = faker.regexify("[A-Z]{1}[a-z]{5}[0-9]{2}[@#$%]{1}");
    Response response =
        given()
            .baseUri(Constants.baseUri)
            .body(
                new RegisterPostRequest()
                    .firstName(faker.name().firstName())
                    .lastName(faker.name().lastName())
                    .password(password)
                    .confirmPassword(password)
                    .groupId("5328c91e-fc40-11f0-8e00-5000e6331276"))
            .post(registerEndpoint);
    return response;
  }
}
