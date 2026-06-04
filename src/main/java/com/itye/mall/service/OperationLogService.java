package com.itye.mall.service;

import com.itye.mall.entity.OperationLog;
import com.itye.mall.mapper.OperationLogMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OperationLogService {
    private final OperationLogMapper operationLogMapper;

    public OperationLogService(OperationLogMapper operationLogMapper) {
        this.operationLogMapper = operationLogMapper;
    }

    public void write(Long adminId, String action, String targetType, Object targetId, String detailJson) {
        operationLogMapper.insert(OperationLog.builder()
                .adminId(adminId)
                .action(action)
                .targetType(targetType)
                .targetId(targetId == null ? null : String.valueOf(targetId))
                .detailJson(detailJson)
                .createdAt(LocalDateTime.now())
                .build());
    }
}
