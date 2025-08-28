package com.springdemo.jiraapidashboard.service;


import com.springdemo.jiraapidashboard.DTO.JiraIssueDto;
import lombok.RequiredArgsConstructor;
import org.json.JSONException;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;


@Service
@RequiredArgsConstructor
public class JiraService {

    private final WebClient jiraWebClient;

    public List<JiraIssueDto> getMyIssues() throws JSONException {
        String json = jiraWebClient.get()
                .uri("/rest/api/3/search?jql=assignee=currentUser()")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        List<JiraIssueDto> issues = new ArrayList<>();
        JSONObject root = new JSONObject(json);
        JSONArray arr = root.getJSONArray("issues");

        for (int i = 0; i < arr.length(); i++) {
            JSONObject issue = arr.getJSONObject(i);

            JiraIssueDto dto = new JiraIssueDto();
            dto.setKey(issue.getString("key"));
            dto.setSummary(issue.getJSONObject("fields").getString("summary"));
            dto.setStatus(issue.getJSONObject("fields")
                    .getJSONObject("status")
                    .getString("name"));

            JSONObject assignee = issue.getJSONObject("fields").optJSONObject("assignee");
            dto.setAssignee(assignee != null ? assignee.optString("displayName", "Unassigned") : "Unassigned");

            issues.add(dto);
        }
        return issues;
    }

    public void createIssue(String summary, String description, String projectKey, String issueType) {
        System.out.println("Task sent: " + summary + ", " + description + ", " + projectKey + ", " + issueType);
        String payload = String.format(
                """
                {
                  "fields": {
                    "project": { "key": "%s" },
                    "summary": "%s",
                    "description": "%s",
                    "issuetype": { "name": "%s" }
                  }
                }
                """, projectKey, summary, description != null ? description : "", issueType
        );

        jiraWebClient.post()
                .uri("/rest/api/3/issue")
                .header("Content-Type", "application/json")
                .bodyValue(payload)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}