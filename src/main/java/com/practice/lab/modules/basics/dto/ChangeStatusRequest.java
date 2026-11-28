package com.practice.lab.modules.basics.dto;

import com.practice.lab.modules.basics.model.CaseStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(@NotNull CaseStatus status) {
}
