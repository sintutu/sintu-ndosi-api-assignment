package transport.dto;

public class LoginResponse {

  private LoginUserResponse user;
  private String token;

  public LoginUserResponse getUser() {
    return user;
  }

  public String getToken() {
    return token;
  }
}