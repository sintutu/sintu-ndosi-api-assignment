package domain.objects;

import java.time.LocalDate;

/**
 * Represents a group with its details and capacity information. 🟩 Group * Clean * Safe types
 * (LocalDate) * Can hold logic 👉 “what I believe is true”
 */
public class Group {

  private final String id;
  private final String name;
  private final String description;
  private final int year;
  private final LocalDate startDate;
  private final int maxCapacity;
  private final int currentCount;

  public Group(
      String id,
      String name,
      String description,
      int year,
      LocalDate startDate,
      int maxCapacity,
      int currentCount) {

    this.id = id;
    this.name = name;
    this.description = description;
    this.year = year;
    this.startDate = startDate;
    this.maxCapacity = maxCapacity;
    this.currentCount = currentCount;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public int getYear() {
    return year;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public int getMaxCapacity() {
    return maxCapacity;
  }

  public int getCurrentCount() {
    return currentCount;
  }

  public boolean isOverCapacity() {
    return currentCount > maxCapacity;
  }
}
