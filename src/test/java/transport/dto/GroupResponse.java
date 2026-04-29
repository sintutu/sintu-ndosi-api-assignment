package transport.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO representing a group as returned by the API. 🟦 GroupResponse * Still transport * Handles
 * weird casing (Id, StartDate) * Strings instead of real types
 */
public class GroupResponse {

  @JsonProperty("Id")
  private String id;

  @JsonProperty("Name")
  private String name;

  @JsonProperty("Description")
  private String description;

  @JsonProperty("Year")
  private Integer year;

  @JsonProperty("StartDate")
  private String startDate;

  @JsonProperty("MaxCapacity")
  private Integer maxCapacity;

  @JsonProperty("CurrentCount")
  private Integer currentCount;

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public Integer getYear() {
    return year;
  }

  public String getStartDate() {
    return startDate;
  }

  public Integer getMaxCapacity() {
    return maxCapacity;
  }

  public Integer getCurrentCount() {
    return currentCount;
  }
}
