package com.travel.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Map;
import java.util.Optional;

@Service
public class OpenWeatherService implements WeatherService {

    @Value("${weather.api.key:}")
    private String apiKey;

    @Value("${weather.api.url:https://api.openweathermap.org}")
    private String apiBase;

    private final RestTemplate rest = new RestTemplate();

    @Override
    public Optional<WeatherForecast> getWeatherFor(String location, LocalDate date) {
        // If no API key provided, return empty so caller can handle fallback
        if (apiKey == null || apiKey.isBlank()) return Optional.empty();

        try {
            // Use simple geocoding to get coords for the location name
            String geoUrl = String.format("%s/geo/1.0/direct?q=%s&limit=1&appid=%s", apiBase, location.replace(" ", "%20"), apiKey);
            ResponseEntity<Map[]> geoResp = rest.getForEntity(geoUrl, Map[].class);
            Map[] geo = geoResp.getBody();
            if (geo == null || geo.length == 0) return Optional.empty();
            Map first = geo[0];
            Double lat = ((Number) first.get("lat")).doubleValue();
            Double lon = ((Number) first.get("lon")).doubleValue();

            // Call One Call timemachine/forecast (use daily forecast)
            String oneCallUrl = String.format("%s/data/2.5/onecall?lat=%s&lon=%s&exclude=minutely,hourly,alerts&units=metric&appid=%s", apiBase, lat, lon, apiKey);
            ResponseEntity<Map> weatherResp = rest.getForEntity(oneCallUrl, Map.class);
            Map body = weatherResp.getBody();
            if (body == null) return Optional.empty();

            // find matching daily entry by date
            Object dailyObj = body.get("daily");
            if (!(dailyObj instanceof java.util.List)) return Optional.empty();
            java.util.List daily = (java.util.List) dailyObj;

            long targetEpoch = date.atStartOfDay().toEpochSecond(ZoneOffset.UTC);

            for (Object o : daily) {
                Map day = (Map) o;
                Number dt = (Number) day.get("dt");
                if (dt == null) continue;
                long dayEpoch = dt.longValue();
                // compare dates by epoch day
                Instant inst = Instant.ofEpochSecond(dayEpoch);
                LocalDate d = inst.atZone(ZoneOffset.UTC).toLocalDate();
                if (d.equals(date)) {
                    Map temp = (Map) day.get("temp");
                    Double dayTemp = temp != null && temp.get("day") instanceof Number ? ((Number) temp.get("day")).doubleValue() : null;
                    java.util.List weatherList = (java.util.List) day.get("weather");
                    String summary = null;
                    if (weatherList != null && !weatherList.isEmpty()) {
                        Map w = (Map) weatherList.get(0);
                        summary = (String) w.get("description");
                    }
                    return Optional.of(new WeatherForecast(summary, dayTemp));
                }
            }

        } catch (Exception e) {
            // swallow and return empty so caller can fallback
        }

        return Optional.empty();
    }
}
