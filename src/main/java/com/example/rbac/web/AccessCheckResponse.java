package com.example.rbac.web;

public record AccessCheckResponse(boolean allowed, String reason) {}