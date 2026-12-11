package com.example.rbac.engine;

import com.example.rbac.domain.AccessOperation;

public record AccessRequest(Long userId, String templateCode, String fieldName, AccessOperation operation) {}
