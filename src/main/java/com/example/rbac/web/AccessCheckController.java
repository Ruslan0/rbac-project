package com.example.rbac.web;

import com.example.rbac.engine.AccessDecision;
import com.example.rbac.engine.AccessEvaluationService;
import com.example.rbac.engine.AccessRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/access")
public class AccessCheckController {

    private final AccessEvaluationService evaluationService;

    public AccessCheckController(AccessEvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @PostMapping("/check")
    public AccessCheckResponse check(@RequestBody AccessRequest request) {
        AccessDecision decision = evaluationService.evaluate(request);
        return switch (decision) {
            case AccessDecision.Allowed allowed -> new AccessCheckResponse(true, "Access granted.");
            case AccessDecision.Denied denied   -> new AccessCheckResponse(false, denied.reason());
        };
    }

    @PostMapping("/cache/evict")
    public ResponseEntity<Map<String, String>> evictCache() {
        evaluationService.evictAllPermissions();
        return ResponseEntity.ok(Map.of("status", "Cache evicted"));
    }

}