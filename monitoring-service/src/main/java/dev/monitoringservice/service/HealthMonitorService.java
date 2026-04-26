package dev.monitoringservice.service;

import dev.monitoringservice.dto.MonitoringAlert;
import dev.monitoringservice.producer.MonitoringProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HealthMonitorService {

    private final DiscoveryClient discoveryClient;
    private final MonitoringProducer monitoringProducer;

    // Liste des services critiques à surveiller pour Tiger Construction
    private final List<String> criticalServices = List.of("project-service", "order-service", "auth-service");

    @Scheduled(fixedRate = 10000) // Vérifie toutes les 10 secondes
    public void checkServices() {
        for (String serviceId : criticalServices) {
            List<org.springframework.cloud.client.ServiceInstance> instances = discoveryClient.getInstances(serviceId);

            if (instances.isEmpty()) {
                monitoringProducer.emitAlert(new MonitoringAlert(
                        serviceId,
                        "DOWN",
                        "Alerte : Aucune instance active trouvée sur Eureka !",
                        LocalDateTime.now()
                ));
            }
        }
    }
}
