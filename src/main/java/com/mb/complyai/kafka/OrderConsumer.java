package com.mb.complyai.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.streams.kstream.KStream;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import java.util.function.Function;

import com.mb.complyai.service.PiiDetectionService;
import com.mb.complyai.service.ComplianceRuleService;
import com.mb.complyai.service.AnonymizationService;
import com.mb.complyai.service.AuditService;

/**
 * Kafka Streams consumer and processor.  Each incoming message is passed
 * through several services in a fixed order: PII detection, compliance rule
 * enforcement, anonymization and auditing.  The final sanitized message
 * becomes the payload published to the output topic defined in
 * {@code application.yml}.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final PiiDetectionService piiDetectionService;
    private final ComplianceRuleService complianceRuleService;
    private final AnonymizationService anonymizationService;
    private final AuditService auditService;

    /**
     * Kafka Streams processing function.  Spring Cloud Stream will bind this
     * function to the input and output topics specified in the application
     * configuration.  For each incoming record the value is processed
     * sequentially by the injected services.
     *
     * @return a function mapping the incoming stream to an outgoing stream
     */
    @Bean
    public Function<KStream<String, String>, KStream<String, String>> process() {
        return input -> input.mapValues(value -> {
            String processed = piiDetectionService.detect(value);
            processed = complianceRuleService.applyRules(processed);
            processed = anonymizationService.anonymize(processed);
            auditService.audit(processed);
            return processed;
        });
    }
}
