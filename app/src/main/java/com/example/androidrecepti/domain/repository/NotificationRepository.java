package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.Notification;
import com.example.androidrecepti.domain.model.NotificationType;
import java.util.List;

public interface NotificationRepository {

    void insert(Notification notification);

    void update(Notification notification);

    void delete(Notification notification);

    Notification getById(String id);

    List<Notification> getAll();

    List<Notification> getByUserId(String userId);

    List<Notification> getUnreadByUserId(String userId);
}