package org.example;

import java.util.Map;

public class ValidationErrorResponse {
    private int status;
    private String error;
    private Map<String, String> errors;

    public ValidationErrorResponse(int status, String error, Map<String, String> errors) {
        this.status = status;
        this.error = error;
        this.errors = errors;
    }

    public int getStatus() {return status;}
    public String getError() {return error;}
    public Map<String, String> getErrors() {return errors;}
}
