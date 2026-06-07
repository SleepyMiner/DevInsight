package com.devinsight.common.dto;

public record LoginRequest (
    String email,
    String password
) {}
