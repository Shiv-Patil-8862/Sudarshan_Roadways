package com.example.sudharshanlogistics.Service;

import com.example.sudharshanlogistics.Entity.Dtos.emailConfig.EmailConfigRequestDto;
import com.example.sudharshanlogistics.Entity.Dtos.emailConfig.EmailConfigResponseDto;
import com.example.sudharshanlogistics.Entity.EmailConfig;

import java.util.UUID;

public interface EmailConfigService {
    EmailConfigResponseDto saveOrUpdate(EmailConfigRequestDto dto);
    EmailConfig getActiveConfig();
    void deleteById(UUID id);

}