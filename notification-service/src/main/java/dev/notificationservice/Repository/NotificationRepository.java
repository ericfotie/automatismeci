package dev.notificationservice.Repository;

import dev.notificationservice.Model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserIdOrderByDateEnvoiDesc(Long userId);

    List<Notification> findByUserIdAndLuFalseOrderByDateEnvoiDesc(Long userId);
    @Modifying
    @Query("UPDATE Notification n SET n.lu = true WHERE n.userId = :userId AND n.lu = false")
    void markAllAsReadForUser(@Param("userId") Long userId);

    List<Notification> findByUserIdAndType(Long userId, Notification.TypeNotification type);

    @Modifying
    @Query("DELETE FROM Notification n WHERE n.dateEnvoi < :dateLimit")
    void deleteOldNotifications(@Param("dateLimit") java.time.LocalDateTime dateLimit);
}