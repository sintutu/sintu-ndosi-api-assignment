package transport.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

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

    // getters & setters
}