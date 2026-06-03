package models.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ReservationRequest {

    @JsonProperty("userId")
    private String userId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("date")
    private String date;

    @JsonProperty("person")
    private String person;

    @JsonProperty("adventure")
    private String adventure;

    public ReservationRequest(String userId, String name, String date, String person, String adventure) {
        this.userId = userId;
        this.name = name;
        this.date = date;
        this.person = person;
        this.adventure = adventure;
    }
}