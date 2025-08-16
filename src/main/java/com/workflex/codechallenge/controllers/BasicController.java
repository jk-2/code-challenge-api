package com.workflex.codechallenge.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@RestController
public class BasicController {

    @Value("${country.api.url}")
    private String countryApiUrl;

    @Value("${API_KEY}")
    private String apiKey;

    @RequestMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

    @GetMapping(value = "/clienthello")
    public String clienthello() {
        String uri = "http://localhost:8080/hello";
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(uri, String.class);
    }

    @GetMapping(value ="/countries")
    public List<Object> getCountries() {
        String url = countryApiUrl += "all?access_key=" + apiKey;
        RestTemplate restTemplate = new RestTemplate();
        Object[] countries = restTemplate.getForObject(url, Object[].class);

        return Arrays.asList(countries);
    }
}
