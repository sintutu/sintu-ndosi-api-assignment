package transport.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProfileResponse {

  @JsonProperty("Id")
  private String id;

  @JsonProperty("FirstName")
  private String firstName;

  @JsonProperty("LastName")
  private String lastName;

  @JsonProperty("Email")
  private String email;

  @JsonProperty("ProfileImage")
  private String profileImage;

  @JsonProperty("Role")
  private String role;

  @JsonProperty("LinkedIn")
  private String linkedIn;

  @JsonProperty("PhoneNumber")
  private String phoneNumber;

  @JsonProperty("YearsOfExperience")
  private Integer yearsOfExperience;

  @JsonProperty("CreatedAt")
  private String createdAt;

  @JsonProperty("UpdatedAt")
  private String updatedAt;

  @JsonProperty("IsActive")
  private Integer isActive;

  public String getId() {
    return id;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getEmail() {
    return email;
  }

  public String getProfileImage() {
    return profileImage;
  }

  public String getRole() {
    return role;
  }

  public String getLinkedIn() {
    return linkedIn;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public Integer getYearsOfExperience() {
    return yearsOfExperience;
  }

  public String getCreatedAt() {
    return createdAt;
  }

  public String getUpdatedAt() {
    return updatedAt;
  }

  public Integer getIsActive() {
    return isActive;
  }
}
