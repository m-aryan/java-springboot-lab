package com.practice.lab.modules.basics.dto;

import com.practice.lab.modules.basics.model.AppUser;

public record UserSummary(
        Long id,
        String name
) {
    public static UserSummary from(AppUser user) {
        return new UserSummary(
                user.getId(),
                user.getName()
        );
    }
}
