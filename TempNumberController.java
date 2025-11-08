package com.example.tempnumber.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;

import java.time.Instant;

@RestController
@RequestMapping("/api")
public class TempNumberController {

    private final String API_KEY = System.getenv("SMS_API_KEY");
    private final String BASE_URL = "https://api.sms-activate.org/stubs/handler_api.php";
    private final RestTemplate restTemplate;

    public TempNumberController() {
        SimpleClientHttpRequestFactory rf = new SimpleClientHttpRequestFactory();
        rf.setConnectTimeout(5000);
        rf.setReadTimeout(10000);
        this.restTemplate = new RestTemplate(rf);
    }

    private ResponseEntity<String> handleMissingKey() {
        String msg = "{"error":"server_missing_api_key","time":"" + Instant.now().toString() }";
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(msg);
    }

    @GetMapping("/getNumber")
    public ResponseEntity<String> getNumber(@RequestParam(defaultValue = "ot") String service,
                                            @RequestParam(defaultValue = "0") String country) {
        if (API_KEY == null || API_KEY.isBlank()) return handleMissingKey();
        String url = String.format("%s?action=getNumber&service=%s&country=%s&api_key=%s",
                BASE_URL, service, country, API_KEY);
        try {
            String response = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(response);
        } catch (RestClientException ex) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("{"error":"upstream_fetch_failed","message":"" + ex.getMessage() + ""}");
        }
    }

    @GetMapping("/getSMS")
    public ResponseEntity<String> getSMS(@RequestParam String id) {
        if (API_KEY == null || API_KEY.isBlank()) return handleMissingKey();
        String url = String.format("%s?action=getStatus&id=%s&api_key=%s", BASE_URL, id, API_KEY);
        try {
            String response = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(response);
        } catch (RestClientException ex) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("{"error":"upstream_fetch_failed","message":"" + ex.getMessage() + ""}");
        }
    }

    @GetMapping("/cancelNumber")
    public ResponseEntity<String> cancelNumber(@RequestParam String id) {
        if (API_KEY == null || API_KEY.isBlank()) return handleMissingKey();
        String url = String.format("%s?action=setStatus&status=8&id=%s&api_key=%s", BASE_URL, id, API_KEY);
        try {
            String response = restTemplate.getForObject(url, String.class);
            return ResponseEntity.ok(response);
        } catch (RestClientException ex) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body("{"error":"upstream_fetch_failed","message":"" + ex.getMessage() + ""}");
        }
    }
}
