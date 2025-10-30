package com.mb.complyai.service;

import java.time.Instant;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.mb.complyai.model.AuditLog;
import com.mb.complyai.repository.AuditRepository;

/**
 * Service that records audit information about processed messages.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;

    /**
     * Persist an audit record.
     *
     * @param payload the order JSON
     * @param anonymizationPlan the anonymizationPlan
     */
    public void audit(String payload, String anonymizationPlan) {
        AuditLog logEntry = AuditLog.builder()
                .redactionPlanApplied(anonymizationPlan)
                .processedAt(Instant.now())
                .build();
        auditRepository.save(logEntry);
        log.debug("Audit log persisted for processed message");
    }
}
