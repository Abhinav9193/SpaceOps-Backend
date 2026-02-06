package com.spaceops.dashboard.dto;

public class AISummaryRequest {
    private String events;

    public AISummaryRequest() {
    }

    public AISummaryRequest(String events) {
        this.events = events;
    }

    public String getEvents() {
        return events;
    }

    public void setEvents(String events) {
        this.events = events;
    }
}
