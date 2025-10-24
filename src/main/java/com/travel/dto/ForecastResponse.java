package com.travel.dto;

import java.time.LocalDate;

public class ForecastResponse {
    private Long routeId;
    private LocalDate date;
    private String weatherSummary;
    private Double temperatureCelsius;
    private String flowLevel; // LOW, MEDIUM, HIGH
    private Long confirmedBookings;
    private Integer totalSeats;

    public ForecastResponse() {}

    // Getters and setters
    public Long getRouteId() { return routeId; }
    public void setRouteId(Long routeId) { this.routeId = routeId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getWeatherSummary() { return weatherSummary; }
    public void setWeatherSummary(String weatherSummary) { this.weatherSummary = weatherSummary; }

    public Double getTemperatureCelsius() { return temperatureCelsius; }
    public void setTemperatureCelsius(Double temperatureCelsius) { this.temperatureCelsius = temperatureCelsius; }

    public String getFlowLevel() { return flowLevel; }
    public void setFlowLevel(String flowLevel) { this.flowLevel = flowLevel; }

    public Long getConfirmedBookings() { return confirmedBookings; }
    public void setConfirmedBookings(Long confirmedBookings) { this.confirmedBookings = confirmedBookings; }

    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
}
