package dev.orderservice.Kafka;

import dev.orderservice.dto.UserEvent;
import dev.orderservice.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserProducer {

    private final KafkaTemplate<String, UserEvent> kafkaTemplate;

    private static final String USER_TOPIC = "user-events-topic";

    public void emitUserEvent(UserResponseDto user, String actionType) {
        // Correction ici : Utilisation exacte des noms de champs définis dans votre Record UserEvent
        UserEvent event = UserEvent.builder()
                .userId(user.id())
                .email(user.email())
                .nom(user.firstName() + " " + user.lastName())
                .typeEvenement(actionType)
                .build();

        log.info("Émission vers Kafka -> Action: {}, Utilisateur: {}", actionType, user.email());

        try {
            this.kafkaTemplate.send(USER_TOPIC, event);
        } catch (Exception e) {
            log.error("Échec de l'envoi Kafka pour l'utilisateur {} : {}", user.id(), e.getMessage());
        }
    }
}