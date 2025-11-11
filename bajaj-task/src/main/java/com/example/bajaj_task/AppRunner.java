package com.example.bajajtask;

// Imports for the DTO classes in your 'dto' package
import com.example.bajajtask.dto.WebhookRequest;
import com.example.bajajtask.dto.WebhookResponse;
import com.example.bajajtask.dto.SolutionRequest;

// Imports for Spring Boot and HTTP requests
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@Component // Tells Spring to run this class on startup
public class AppRunner implements CommandLineRunner {

    /**
     * This method runs automatically when the Spring Boot application starts.
     */
    @Override
    public void run(String... args) throws Exception {

        System.out.println("--- TASK STARTED ---");
        RestTemplate restTemplate = new RestTemplate();

        // =======================================================
        // STEP 1: Send First POST Request to Generate Webhook
        [cite_start]// [cite: 8, 11]
        // =======================================================

        [cite_start]String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA"; [cite: 11]

        // !!! 1. YOU MUST CHANGE THESE DETAILS !!!
        WebhookRequest firstRequest = new WebhookRequest(
                "Ankitha",      // Put your name here
                "U25UV22T006003",    // Put your registration number here (e.g., "REG12347")
                "ankitha.anantha@campusuvce.in" // Put your email here
        ); [cite_start]// [cite: 13-15]

        System.out.println("Sending first request for: " + firstRequest.getRegNo());

        // Send the request and get the response
        WebhookResponse response = restTemplate.postForObject(
                generateUrl,
                firstRequest,
                WebhookResponse.class
        );

        // Check if the response is valid
        if (response == null || response.getWebhookURL() == null) {
            System.err.println("Failed to get webhook response. Stopping task.");
            return;
        }

        System.out.println("Successfully received Webhook URL: " + response.getWebhookURL());
        System.out.println("Successfully received Access Token."); [cite_start]// [cite: 18, 19]

        // =======================================================
        // STEP 2: Define Your SQL Solution
        // =======================================================

        // !!! 2. YOU MUST CHANGE THIS QUERY !!!
        [cite_start]// Check your regNo (odd/even) [cite: 20] [cite_start]and solve the correct problem from the Google Drive links[cite: 22, 24].
        String myFinalQuery = "SELECT * FROM my_table WHERE id = 1;"; // <-- PUT YOUR SQL QUERY HERE


        // =======================================================
        // STEP 3: Send Your Solution to the Webhook
        [cite_start]// [cite: 26, 31-33]
        // =======================================================

        String submissionUrl = response.getWebhookURL(); // Get URL from Step 1 response
        String accessToken = response.getAccessToken(); [cite_start]// Get token from Step 1 response [cite: 19]

        [cite_start]// Create the JSON body [cite: 31-33]
        SolutionRequest solutionBody = new SolutionRequest(myFinalQuery);

        // Set the required HTTP headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON); [cite_start]// [cite: 29]
        headers.set("Authorization", accessToken); [cite_start]// [cite: 28]

        // Combine body and headers into a request
        HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionBody, headers);

        System.out.println("Submitting final query to webhook...");

        // Send the final POST request
        ResponseEntity<String> submissionResponse = restTemplate.postForEntity(
                [cite_start]submissionUrl, // This is the URL from the first request's response [cite: 18]
                entity,
                String.class
        );

        System.out.println("--- TASK COMPLETE ---");
        System.out.println("Submission Status: " + submissionResponse.getStatusCode());
        System.out.println("Submission Response Body: " + submissionResponse.getBody());
    }
}