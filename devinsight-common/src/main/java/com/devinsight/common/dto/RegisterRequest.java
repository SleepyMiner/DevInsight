package com.devinsight.common.dto;

public record RegisterRequest (
    String email,
    String password,
    String role
) {}
