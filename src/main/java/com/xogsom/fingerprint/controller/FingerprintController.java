package com.xogsom.fingerprint.controller;

import com.xogsom.fingerprint.model.CreateTemplateRequest;
import com.xogsom.fingerprint.model.CreateTemplateResponse;
import com.xogsom.fingerprint.model.MatchRequest;
import com.xogsom.fingerprint.model.MatchResponse;
import com.xogsom.fingerprint.service.SourceAfisService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fingerprint")
@CrossOrigin(origins = "*")
public class FingerprintController {

    private final SourceAfisService sourceAfisService;

    public FingerprintController(SourceAfisService sourceAfisService) {
        this.sourceAfisService = sourceAfisService;
    }

    @GetMapping("/health")
    public CreateTemplateResponse health() {
        return new CreateTemplateResponse(true, "ok", null);
    }

    @PostMapping("/template")
    public CreateTemplateResponse createTemplate(@RequestBody CreateTemplateRequest request) {
        try {
            if (request.getImageBase64() == null || request.getImageBase64().isBlank()) {
                return new CreateTemplateResponse(false, "Fingerprint image is required", null);
            }

            String templateBase64 = sourceAfisService.createTemplateBase64(request.getImageBase64());
            return new CreateTemplateResponse(
                true,
                "Fingerprint template created successfully",
                templateBase64
            );
        } catch (Exception e) {
            return new CreateTemplateResponse(false, e.getMessage(), null);
        }
    }

    @PostMapping("/match")
    public MatchResponse match(@RequestBody MatchRequest request) {
        try {
            if (request.getRegisteredTemplateBase64() == null || request.getRegisteredTemplateBase64().isBlank()) {
                return new MatchResponse(false, false, 0.0, "Registered fingerprint template is required");
            }

            if (request.getProbeImageBase64() == null || request.getProbeImageBase64().isBlank()) {
                return new MatchResponse(false, false, 0.0, "Probe fingerprint image is required");
            }

            SourceAfisService.MatchResult result = sourceAfisService.matchTemplateWithProbe(
                request.getRegisteredTemplateBase64(),
                request.getProbeImageBase64()
            );

            return new MatchResponse(
                true,
                result.isMatched(),
                result.getScore(),
                result.isMatched()
                    ? "Fingerprint verified successfully"
                    : "Fingerprint does not match"
            );
        } catch (Exception e) {
            return new MatchResponse(false, false, 0.0, e.getMessage());
        }
    }
}