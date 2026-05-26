package com.day6assesment.services;


import java.util.ArrayList;
import java.util.List;

import com.day6assesment.exceptions.*;
import com.day6assesment.models.*;

public class IssueService {

    private List<Issue> issueList = new ArrayList<>();

    public void addIssue(Issue issue)
            throws InvalidSeverityException,
                   EmptyTitleException {

        if (issue.getTitle() == null
                || issue.getTitle().trim().isEmpty()) {

            throw new EmptyTitleException(
                    "Issue title cannot be empty"
            );
        }

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            String severity = bug.getSeverity();

            if (!(severity.equalsIgnoreCase("Low")
                    || severity.equalsIgnoreCase("Medium")
                    || severity.equalsIgnoreCase("High"))) {

                throw new InvalidSeverityException(
                        "Severity must be Low, Medium or High"
                );
            }
        }

        issueList.add(issue);

        System.out.println("Issue added successfully");
    }

    public void displayAllIssues() {

        if (issueList.isEmpty()) {

            System.out.println("No issues found");

            return;
        }

        for (Issue issue : issueList) {

            issue.displayDetails();
        }
    }

    public List<Issue> getIssuesByType(String type) {

        List<Issue> filteredList = new ArrayList<>();

        for (Issue issue : issueList) {

            if (issue.getType().equalsIgnoreCase(type)) {

                filteredList.add(issue);
            }
        }

        return filteredList;
    }
}