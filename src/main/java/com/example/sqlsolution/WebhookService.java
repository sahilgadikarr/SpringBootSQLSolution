package com.example.sqlsolution;

import com.example.sqlsolution.model.GenerateWebhookRequest;
import com.example.sqlsolution.model.GenerateWebhookResponse;
import com.example.sqlsolution.model.SubmitSolutionRequest;
import com.example.sqlsolution.util.SqlSolver;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private final RestTemplate restTemplate = new RestTemplate();

    public void executeFlow() {
        try {
            // Step 1: Call generateWebhook API
            GenerateWebhookRequest req = new GenerateWebhookRequest(
                    "Sahil Gadikar",
                    "1RF22IS069",
                    "john@example.com"
            );

            ResponseEntity<GenerateWebhookResponse> response =
                    restTemplate.postForEntity(
                            "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA",
                            req,
                            GenerateWebhookResponse.class
                    );

            if (response.getBody() == null) {
                System.out.println("❌ No response from webhook API");
                return;
            }

            String webhookUrl = response.getBody().getWebhook();
            String token = response.getBody().getAccessToken();
            String regNo = req.getRegNo();

            System.out.println("✅ Webhook URL: " + webhookUrl);
            System.out.println("✅ AccessToken received.");

            // Step 2: Solve SQL
            String sqlQuery = SqlSolver.solve(regNo);
            System.out.println("✅ Generated SQL Query: " + sqlQuery);

            // Step 3: Submit SQL to webhook
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", token);

            SubmitSolutionRequest submit = new SubmitSolutionRequest(sqlQuery);
            HttpEntity<SubmitSolutionRequest> entity = new HttpEntity<>(submit, headers);

            restTemplate.postForEntity(webhookUrl, entity, String.class);

            System.out.println("✅ SQL Solution submitted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
