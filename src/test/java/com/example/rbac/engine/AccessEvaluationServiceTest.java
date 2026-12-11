package com.example.rbac.engine;

import com.example.rbac.domain.*;
import com.example.rbac.repository.AppUserRepository;
import com.example.rbac.repository.PermissionRuleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccessEvaluationServiceTest {

    @Mock
    private AppUserRepository userRepository;

    @Mock
    private PermissionRuleRepository ruleRepository;

    @InjectMocks
    private AccessEvaluationService evaluationService;

    @Test
    void shouldAllowAccessWhenPermissionExists() {
        Role adminRole = Role.builder().id(1L).name("ADMIN").build();
        AppUser user = AppUser.builder().id(1L).roles(Set.of(adminRole)).build();
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(ruleRepository.findAllByRolesAndResourceTemplateCode(Set.of(adminRole), "DOC_TEMPLATE"))
            .thenReturn(Collections.singletonList(
                PermissionRule.builder().operations(Set.of(AccessOperation.WRITE)).build()
            ));

        AccessRequest request = new AccessRequest(1L, "DOC_TEMPLATE", "field1", AccessOperation.WRITE);
        AccessDecision decision = evaluationService.evaluate(request);

        assertTrue(decision instanceof AccessDecision.Allowed);
    }

    @Test
    void shouldDenyAccessWhenNoRoles() {
        AppUser user = AppUser.builder().id(1L).roles(Collections.emptySet()).build();
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        AccessRequest request = new AccessRequest(1L, "DOC_TEMPLATE", "field1", AccessOperation.WRITE);
        AccessDecision decision = evaluationService.evaluate(request);

        assertTrue(decision instanceof AccessDecision.Denied);
    }

    @Test
    void shouldDenyAccessWhenRoleHasDifferentPermission() {
        Role userRole = Role.builder().id(1L).name("USER").build();
        AppUser user = AppUser.builder().id(1L).roles(Set.of(userRole)).build();
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(ruleRepository.findAllByRolesAndResourceTemplateCode(Set.of(userRole), "DOC_TEMPLATE"))
            .thenReturn(Collections.singletonList(
                PermissionRule.builder().operations(Set.of(AccessOperation.READ)).build()
            ));

        AccessRequest request = new AccessRequest(1L, "DOC_TEMPLATE", "field1", AccessOperation.WRITE);
        AccessDecision decision = evaluationService.evaluate(request);

        assertTrue(decision instanceof AccessDecision.Denied);
    }
}
