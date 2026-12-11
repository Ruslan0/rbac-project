package com.example.rbac.security;

import com.example.rbac.domain.AccessOperation;
import com.example.rbac.engine.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("accessGuard")
@RequiredArgsConstructor
public class AccessGuard {
    private final AccessEvaluationService evaluationService;

    public boolean check(Long userId, String templateCode, String fieldName, AccessOperation operation) {
         AccessRequest request = new AccessRequest(userId, templateCode, fieldName, operation);
         return evaluationService.evaluate(request) instanceof AccessDecision.Allowed;
    }
}
