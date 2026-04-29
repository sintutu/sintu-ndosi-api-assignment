package domain.objects;

import java.time.LocalDateTime;

public class UserProfile {

  private final String id;
  private final String email;
  private final Role role;
  private final boolean isActive;
  private final LocalDateTime createdAt;

  public UserProfile(
      String id, String email, Role role, boolean isActive, LocalDateTime createdAt) {

    this.id = id;
    this.email = email;
    this.role = role;
    this.isActive = isActive;
    this.createdAt = createdAt;
  }

  public String getId() {
    return id;
  }

  public String getEmail() {
    return email;
  }

  public Role getRole() {
    return role;
  }

  public boolean isActive() {
    return isActive;
  }

  public boolean isAdmin() {
    return role == Role.ADMIN;
  }
}
