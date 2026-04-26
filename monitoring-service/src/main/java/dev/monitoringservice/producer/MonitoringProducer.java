package dev.monitoringservice.producer;

import dev.monitoringservice.dto.MonitoringAlert;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MonitoringProducer {
    private final KafkaTemplate<String, MonitoringAlert> kafkaTemplate;
    private static final String TOPIC = "monitoring-alerts";

    public MonitoringProducer(KafkaTemplate<String, MonitoringAlert> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void emitAlert(MonitoringAlert alert) {
        log.warn("🚨 [Monitoring] Envoi d'alerte pour le service : {}", alert.serviceName());
        kafkaTemplate.send(TOPIC, alert.serviceName(), alert);
}}
