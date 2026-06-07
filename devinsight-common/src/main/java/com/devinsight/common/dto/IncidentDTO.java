package com.devinsight.common.dto;

import com.devinsight.common.enums.IncidentStatus;
import com.devinsight.common.enums.Severity;
import java.time.Instant;
import java.util.UUID;


public record IncidentDTO(
    UUID id,
    String serviceName,
    String title,
    String description,
    Severity severity,
    IncidentStatus status,
    Instant startedAt,
    Instant resolvedAt,
    String aiAnallysis
) {}