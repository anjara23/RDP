package com.GFA.RDP.api.dto;

import jakarta.validation.constraints.NotBlank;
public record AddClientRequest(
        boolean reserved
) {}