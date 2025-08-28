package com.springdemo.jiraapidashboard.controller;


import com.springdemo.jiraapidashboard.DTO.JiraIssueDto;
import com.springdemo.jiraapidashboard.service.JiraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
@RequiredArgsConstructor
public class JiraController {

    private final JiraService jiraService;

    @GetMapping("/my-issues")
    public String getMyIssues(Model model) throws Exception {
        List<JiraIssueDto> issues = jiraService.getMyIssues();
        model.addAttribute("issues", issues);
        return "issues"; // will look for issues.html in templates
    }

    @PostMapping("/create-issue")
    public String createIssue(@RequestParam String summary,
                              @RequestParam String description,
                              @RequestParam String projectKey,
                              @RequestParam String issueType) {

        jiraService.createIssue(summary, description, projectKey, issueType);
        return "redirect:/my-issues"; // redirect back to the dashboard
    }
}
