package com.xogsom.fingerprint.model;

public class CreateTemplateResponse {
    private boolean success;
    private String message;
    private String templateBase64;

    public CreateTemplateResponse() {
    }

    public CreateTemplateResponse(boolean success, String message, String templateBase64) {
        this.success = success;
        this.message = message;
        this.templateBase64 = templateBase64;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getTemplateBase64() {
        return templateBase64;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTemplateBase64(String templateBase64) {
        this.templateBase64 = templateBase64;
    }
}