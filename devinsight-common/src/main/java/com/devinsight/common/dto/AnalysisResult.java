package com.devinsight.common.dto;

import java.util.List;

public record AnalysisResult (
    String rootCause,
    List<String> evidence,
    String suggestedFix,
    double confidence
) {}
