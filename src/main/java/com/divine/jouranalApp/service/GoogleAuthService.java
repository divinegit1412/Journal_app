package com.divine.jouranalApp.service;


import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.repository.UserEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class GoogleAuthService {

    @Value("${GOOGLE_CLIENT_ID}")
    private String clientId ;

    @Value("${GOOGLE_CLIENT_SECRET}")
    private String clientSecret ;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserEntryRepository userEntryRepository;

    @Autowired
    private PasswordEncoder passwordEncoder ;

    public ResponseEntity<Map> sync(String code){

        String tokenEndpoint = "https://oauth2.googleapis.com/token";

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("code", code);
        params.add("client_secret", clientSecret);
        params.add("client_id", clientId );
        params.add("redirect_uri", "https://developers.google.com/oauthplayground");
        params.add("grant_type", "authorization_code");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);


// This will now succeed!
        ResponseEntity<Map> tokenResponse = restTemplate.postForEntity(tokenEndpoint, request, Map.class);

        // Extract the correct token
        String access_token = (String) tokenResponse.getBody().get("access_token");

        String userInfoUrl = "https://www.googleapis.com/oauth2/v2/userinfo?access_token=" + access_token;

        return restTemplate.getForEntity(userInfoUrl, Map.class);

    }

    public void createAccount(String email){

        UserEntry userEntry = new UserEntry();
        userEntry.setEmail(email);
        userEntry.setUsername(email);
        userEntry.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
        userEntry.setRoles(List.of("USER"));
        userEntryRepository.save(userEntry);
    }


}
