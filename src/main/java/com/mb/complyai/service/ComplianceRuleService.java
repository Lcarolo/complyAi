package com.mb.complyai.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.mb.complyai.repository.PiiRulesRepository;
import org.springframework.stereotype.Service;

/**
 * Service check the rulesdb to determine the action to be applied for each entity found
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ComplianceRuleService {

    private final PiiRulesRepository piiRulesRepository;

    /**
     * Determine compliance logic to be applied to the piiFindings.
     *
     * @param piiFindings the JSON containing the PII findings
     * @return anonymizationPlan with the list of findings and action to be applied for each finding
     */
    public String applyRules(String piiFindings) {
        String anonymizationPlan = new String();
        return anonymizationPlan;
    }
}
