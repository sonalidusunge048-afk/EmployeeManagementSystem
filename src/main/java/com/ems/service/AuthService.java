package com.ems.service;

import com.ems.dto.LoginDto;
import com.ems.dto.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);

    String register(RegisterDto registerDto);
}
