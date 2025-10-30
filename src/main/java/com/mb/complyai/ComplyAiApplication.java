package com.mb.complyai;

import org.apache.kafka.streams.kstream.KStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.function.Function;

/**
 * Entry point for the ComplyAI microservice.
 *
 * <p>This application is a very thin wrapper around the Kafka Streams
 * API.  It uses Spring Cloud Stream’s functional programming model to
 * connect a {@link KStream} consumer to a producer.  Records from the
 * source topic {@code emh.order.order-summary.int} are logged and then
 * emitted unchanged to the destination topic
 * {@code emh.complyAi.sanitized-payload.int}.  The wiring for the input
 * and output bindings is declared in {@code application.yml}.
 */
@SpringBootApplication
public class ComplyAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ComplyAiApplication.class, args);
    }

}
