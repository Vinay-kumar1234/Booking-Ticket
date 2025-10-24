package com.travel.service;

import java.time.LocalDate;
import java.util.Optional;

public interface WeatherService {

    /**
     * Try to obtain a simple weather summary for the provided location (name) and date.
     * Implementations may require API keys; if not available, implementations should return an empty Optional.
     */
    Optional<WeatherForecast> getWeatherFor(String location, LocalDate date);

    class WeatherForecast {
        private String summary;
        private Double tempCelsius;

        public WeatherForecast() {}

        public WeatherForecast(String summary, Double tempCelsius) {
            this.summary = summary;
            this.tempCelsius = tempCelsius;
        }

        public String getSummary() { return summary; }
        public void setSummary(String summary) { this.summary = summary; }

        public Double getTempCelsius() { return tempCelsius; }
        public void setTempCelsius(Double tempCelsius) { this.tempCelsius = tempCelsius; }
    }
}
