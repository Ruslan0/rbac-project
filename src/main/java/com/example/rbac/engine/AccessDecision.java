package com.example.rbac.engine;

public sealed interface AccessDecision permits AccessDecision.Allowed, AccessDecision.Denied {
    record Allowed() implements AccessDecision {}
    record Denied(String reason) implements AccessDecision {}
}
