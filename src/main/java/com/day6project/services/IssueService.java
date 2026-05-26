package com.day6project.services;

import com.day6project.models.*;
import com.day6project.exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue)
            throws InvalidSeverityException, EmptyTitleException {

        if (issue.getTitle() == null ||
                issue.getTitle().trim().isEmpty()) {

            throw new EmptyTitleException("Title cannot be empty");
        }

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            String severity = bug.getSeverity();

            if (!(severity.equalsIgnoreCase("Low") ||
                    severity.equalsIgnoreCase("Medium") ||
                    severity.equalsIgnoreCase("High"))) {

                throw new InvalidSeverityException(
                        "Severity must be Low, Medium, or High");
            }
        }

        issues.add(issue);

        System.out.println("Issue added successfully.");
    }

    public void displayAllIssues() {

        for (Issue issue : issues) {
            issue.displayDetails();
            System.out.println("-------------------");
        }
    }

    public List<Issue> getIssuesByType(String type) {

        List<Issue> filtered = new ArrayList<>();

        for (Issue issue : issues) {

            if (issue.getType().equalsIgnoreCase(type)) {
                filtered.add(issue);
            }
        }

        return filtered;
    }
}