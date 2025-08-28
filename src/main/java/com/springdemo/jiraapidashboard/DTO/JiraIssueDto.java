package com.springdemo.jiraapidashboard.DTO;


import lombok.Data;

@Data
public class JiraIssueDto {
    @Override
    public String toString() {
        return "JiraIssueDto{" +
                "key='" + key + '\'' +
                ", summary='" + summary + '\'' +
                ", status='" + status + '\'' +
                ", assignee='" + assignee + '\'' +
                '}';
    }

    private String key;

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    private String summary;
    private String status;
    private String assignee;
}