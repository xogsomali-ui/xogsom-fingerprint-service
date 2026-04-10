package com.xogsom.fingerprint.service;

import com.machinezoo.sourceafis.FingerprintImage;
import com.machinezoo.sourceafis.FingerprintImageOptions;
import com.machinezoo.sourceafis.FingerprintMatcher;
import com.machinezoo.sourceafis.FingerprintTemplate;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
public class SourceAfisService {
    private static final double MATCH_THRESHOLD = 40.0;
    private static final double IMAGE_DPI = 500.0;

    public String createTemplateBase64(String imageBase64) {
        byte[] imageBytes = Base64.getDecoder().decode(imageBase64);
        FingerprintTemplate template = createTemplateFromImage(imageBytes);
        byte[] serialized = template.toByteArray();
        return Base64.getEncoder().encodeToString(serialized);
    }

    public MatchResult matchTemplateWithProbe(String registeredTemplateBase64, String probeImageBase64) {
        byte[] templateBytes = Base64.getDecoder().decode(registeredTemplateBase64);
        byte[] probeBytes = Base64.getDecoder().decode(probeImageBase64);

        FingerprintTemplate registeredTemplate = new FingerprintTemplate(templateBytes);
        FingerprintTemplate probeTemplate = createTemplateFromImage(probeBytes);

        double score = new FingerprintMatcher(probeTemplate).match(registeredTemplate);
        boolean matched = score >= MATCH_THRESHOLD;

        return new MatchResult(matched, score);
    }

    private FingerprintTemplate createTemplateFromImage(byte[] imageBytes) {
        FingerprintImage image = new FingerprintImage(
            imageBytes,
            new FingerprintImageOptions().dpi(IMAGE_DPI)
        );
        return new FingerprintTemplate(image);
    }

    public static class MatchResult {
        private final boolean matched;
        private final double score;

        public MatchResult(boolean matched, double score) {
            this.matched = matched;
            this.score = score;
        }

        public boolean isMatched() {
            return matched;
        }

        public double getScore() {
            return score;
        }
    }
}