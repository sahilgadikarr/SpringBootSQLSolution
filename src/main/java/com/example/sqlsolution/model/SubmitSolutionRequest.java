package com.example.sqlsolution.model;

public class SubmitSolutionRequest {
    private String finalQuery;

    public SubmitSolutionRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public String getFinalQuery() {
        return finalQuery;
    }
}
