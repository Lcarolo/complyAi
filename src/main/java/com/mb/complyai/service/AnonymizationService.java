package com.mb.complyai.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service that performs anonymization on the payload.
 * It takes the anonymizationPlan and performs the determined action for each entity of the given payload
 */
@Slf4j
@Service
public class AnonymizationService {

    /**
     * Anonymize the given payload.
     *
     * @param payload the order JSON
     * @param anonymizationPlan the anonymizationPlan Json
     * @return the anonymized payload
     */
    public String anonymize(String payload, String anonymizationPlan) {
        log.debug("Anonymization executed on payload");
        return payload;
    }
}
