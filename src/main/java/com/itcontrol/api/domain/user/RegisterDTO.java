package com.itcontrol.api.domain.user;

public record RegisterDTO(String login, String password, UserRole role) {}
