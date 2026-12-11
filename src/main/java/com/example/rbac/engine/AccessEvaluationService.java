package com.example.rbac.engine;

import com.example.rbac.domain.AccessOperation;
import com.example.rbac.repository.AppUserRepository;
import com.example.rbac.repository.PermissionRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccessEvaluationService {
    private final AppUserRepository userRepository;
    private final PermissionRuleRepository ruleRepository;

    @Cacheable(
            value = "permissions",
            key = "#request.userId() + ':' + #request.templateCode() + ':' + #request.fieldName() + ':' + #request.operation()"
    )
    public AccessDecision evaluate(AccessRequest request) {
        return evaluatePermission(request.userId(), request.templateCode(), request.fieldName(), request.operation());
    }

    public AccessDecision evaluatePermission(Long userId, String templateCode, String fieldName, AccessOperation operation) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        boolean allowed = ruleRepository.findAllByRolesAndResourceTemplateCode(user.getRoles(), templateCode).stream()
            .anyMatch(rule -> rule.getOperations().contains(operation));

        return allowed ? new AccessDecision.Allowed() : new AccessDecision.Denied("User does not have required permissions.");
    }

    @CacheEvict(value = "permissions", allEntries = true)
    public void evictAllPermissions() {
        // No-op: cache eviction is handled by the @CacheEvict annotation
    }
}
