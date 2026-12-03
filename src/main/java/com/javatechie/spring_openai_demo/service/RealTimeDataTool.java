package com.javatechie.spring_openai_demo.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RealTimeDataTool {

    @Autowired
    private RestTemplate restTemplate;

    @Tool(description = "Get current weather for a given city")
    public String getWeatherInformation(@ToolParam(description = "City name like Bangalore, Hyderabad") String city){
        System.out.println("Tool calling: -- Fetching weather information for city: " + city);
        return restTemplate.getForObject("https://api.weatherapi.com/v1/current.json?key=071d0afb1feb42e6bc775240260212&q=" + city, String.class);
    }


    @Tool(description = "Get current time, local time, timezone or clock details for any city")
    public String getTimeZoneInformation(@ToolParam(description = "City name like Bangalore, London") String city) {
        System.out.println("Tool calling: -- Fetching time zone information for city: " + city);
        return restTemplate.getForObject("https://api.weatherapi.com/v1/timezone.json?key=071d0afb1feb42e6bc775240260212&q=" + city, String.class);
    }
}
