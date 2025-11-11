package dto;

public class SolutionRequest {
    package com.example.bajajtask.dto;

    public class SolutionRequest {
        private String finalQuery;

        // Constructor
        public SolutionRequest(String finalQuery) {
            this.finalQuery = finalQuery;
        }

        // Getter and Setter
        public String getFinalQuery() { return finalQuery; }
        public void setFinalQuery(String finalQuery) { this.finalQuery =finalQuery;}
    }
}
