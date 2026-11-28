package com.practice.lab.modules.basics.dto;

import jakarta.validation.constraints.NotNull;

public record AssignCaseRequest(@NotNull Long userId) {
}
