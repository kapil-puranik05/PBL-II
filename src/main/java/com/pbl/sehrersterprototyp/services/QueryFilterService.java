package com.pbl.sehrersterprototyp.services;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class QueryFilterService {

    private final RestTemplate restTemplate = new RestTemplate();

    public int queryCheck(String query){
        String flaskUrl = "http://127.0.0.1:5000/get_prediction";
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.TEXT_PLAIN);
        HttpEntity<String> request = new HttpEntity<>(query,httpHeaders);
        try{
            ResponseEntity<String> response = restTemplate.postForEntity(flaskUrl,request,String.class);
            return Integer.parseInt(response.getBody());
        }
        catch(Exception e){
            e.printStackTrace();
            return -1;
        }
    }
}
