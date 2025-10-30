package com.mb.complyai.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.mb.complyai.repository.PiiRulesRepository;

/**
 * Service responsible for detecting personally identifiable information (PII) within a given payload.
 * The service accesses the rulesdb in order to fetch the elements that should be identified.
 * If there is a match between the rule stored in DB and the provided payload, the element is added to the PII detection list to be returned
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PiiDetectionService {

    private final PiiRulesRepository piiRulesRepository;

    /**
     * Examine the incoming payload for PII.
     * Returns a list of the PII findings present in the payload.
     * @return the list of PII findings
     */
    public String detect(String payload) {
    }
}
