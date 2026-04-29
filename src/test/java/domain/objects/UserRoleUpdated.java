package domain.objects;

public class UserRoleUpdated {

  private final String id;
  private final Role role;

  public UserRoleUpdated(String id, Role role) {
    this.id = id;
    this.role = role;
  }

  public String getId() {
    return id;
  }

  public Role getRole() {
    return role;
  }

  public boolean isAdmin() {
    return role == Role.ADMIN;
  }
}
