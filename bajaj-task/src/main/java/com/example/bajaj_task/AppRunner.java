package com.example.bajaj_task;

public class AppRunner {
    package com.example.bajajtask;

// Import the DTO classes you need
import com.example.bajajtask.dto.WebhookRequest;
import com.example.bajajtask.dto.WebhookResponse;
import com.example.bajajtask.dto.SolutionRequest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

    @Component // Tells Spring to run this
    public class AppRunner implements CommandLineRunner {

        @Override
        public void run(String... args) throws Exception {

            System.out.println("--- TASK STARTED ---");
            RestTemplate restTemplate = new RestTemplate();

            // =======================================================
            // STEP 1: Send First POST Request
            // =======================================================

        [cite_start]String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA"; [cite: 11]

            // !!! 1. CHANGE THESE DETAILS TO YOURS !!!
            WebhookRequest firstRequest = new WebhookRequest(
                    [cite_start]"Ankitha",      // Change this [cite: 13]
            [cite_start]"U25UV22T006003",    // Change this (e.g., "REG12347") [cite: 14]
            [cite_start]"ankitha.anantha@campusuvce.in" // Change this [cite: 15]
        );

            System.out.println("Sending first request with body: " + firstRequest.getRegNo());

            // Send the request
            WebhookResponse response = restTemplate.postForObject(
                    generateUrl,
                    firstRequest,
                    WebhookResponse.class
            );

            if (response == null || response.getWebhookURL() == null) {
                System.err.println("Failed to get webhook response.");
                return;
            }

            System.out.println("Got Webhook URL: " + response.getWebhookURL());
            System.out.println("Got Access Token: " + response.getAccessToken());

            // =======================================================
            // STEP 2: Define Your SQL Solution
            // =======================================================

            // !!! 2. CHANGE THIS QUERY TO YOUR SQL SOLUTION !!!
        [cite_start]// Check your regNo (odd/even) and solve the correct problem [cite: 20-24]
            String myFinalQuery = "SELECT * FROM my_table WHERE id = 1;"; // <-- PUT YOUR QUERY HERE


            // =======================================================
            // STEP 3: Send Your Solution to the Webhook
            // =======================================================

            String submissionUrl = response.getWebhookURL(); [cite_start]// This is the URL from Step 1's response [cite: 18]
            String accessToken = response.getAccessToken(); [cite_start]// This is the token from Step 1's response [cite: 19]

        [cite_start]// Create the JSON body [cite: 31-33]
            SolutionRequest solutionBody = new SolutionRequest(myFinalQuery);

            // Set the headers
            HttpHeaders headers = new HttpHeaders();
        [cite_start]headers.setContentType(MediaType.APPLICATION_JSON); [cite: 29]
        [cite_start]headers.set("Authorization", accessToken); [cite: 28]

            // Create the request entity (body + headers)
            HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionBody, headers);

            System.out.println("Submitting final query: " + myFinalQuery);

            // Send the final request
            ResponseEntity<String> submissionResponse = restTemplate.postForEntity(
                    submissionUrl,
                    entity,
                    String.class
            );

            System.out.println("--- TASK COMPLETE ---");
            System.out.println("Submission Status: " + submissionResponse.getStatusCode());
            System.out.println("Submission Body: " + submissionResponse.getBody());
        }
    }
}
