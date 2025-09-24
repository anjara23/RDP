package com.GFA.RDP.api.dto;

import jakarta.validation.constraints.Min;
public record AddTableRequest(
        @Min(1) int count
) {}
