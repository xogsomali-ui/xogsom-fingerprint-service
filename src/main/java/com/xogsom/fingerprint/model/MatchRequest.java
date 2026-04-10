package com.xogsom.fingerprint.model;

public class MatchRequest {
    private String registeredTemplateBase64;
    private String probeImageBase64;

    public String getRegisteredTemplateBase64() {
        return registeredTemplateBase64;
    }

    public void setRegisteredTemplateBase64(String registeredTemplateBase64) {
        this.registeredTemplateBase64 = registeredTemplateBase64;
    }

    public String getProbeImageBase64() {
        return probeImageBase64;
    }

    public void setProbeImageBase64(String probeImageBase64) {
        this.probeImageBase64 = probeImageBase64;
    }
}