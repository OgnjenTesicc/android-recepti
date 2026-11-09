package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.NotificationDao;
import com.example.androidrecepti.data.local.entity.NotificationEntity;
import com.example.androidrecepti.domain.model.Notification;
import com.example.androidrecepti.domain.model.NotificationType;
import com.example.androidrecepti.domain.repository.NotificationRepository;
import java.util.ArrayList;
import java.util.List;

public class NotificationRepositoryImpl implements NotificationRepository {

    private final NotificationDao notificationDao;

    public NotificationRepositoryImpl(NotificationDao notificationDao) {
        this.notificationDao = notificationDao;
    }

    @Override
    public void insert(Notification notification) {
        notificationDao.insert(convertToEntity(notification));
    }

    @Override
    public void update(Notification notification) {
        notificationDao.update(convertToEntity(notification));
    }

    @Override
    public void delete(Notification notification) {
        notificationDao.delete(convertToEntity(notification));
    }

    @Override
    public Notification getById(String id) {
        NotificationEntity entity = notificationDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Notification> getAll() {
        List<NotificationEntity> entities = notificationDao.getAll();
        List<Notification> notifications = new ArrayList<>();

        for (NotificationEntity entity : entities) {
            notifications.add(convertToModel(entity));
        }

        return notifications;
    }

    @Override
    public List<Notification> getByUserId(String userId) {
        List<NotificationEntity> entities = notificationDao.getByUserId(userId);
        List<Notification> notifications = new ArrayList<>();

        for (NotificationEntity entity : entities) {
            notifications.add(convertToModel(entity));
        }

        return notifications;
    }

    @Override
    public List<Notification> getUnreadByUserId(String userId) {
        List<NotificationEntity> entities =
                notificationDao.getUnreadByUserId(userId);

        List<Notification> notifications = new ArrayList<>();

        for (NotificationEntity entity : entities) {
            notifications.add(convertToModel(entity));
        }

        return notifications;
    }

    private NotificationEntity convertToEntity(Notification notification) {
        NotificationEntity entity = new NotificationEntity();

        entity.setId(notification.getId());
        entity.setUserId(notification.getUserId());
        entity.setTitle(notification.getTitle());
        entity.setMessage(notification.getMessage());
        entity.setType(notification.getType().name());
        entity.setReferenceType(notification.getReferenceType());
        entity.setReferenceId(notification.getReferenceId());
        entity.setRead(notification.isRead());
        entity.setCreatedAt(notification.getCreatedAt());

        return entity;
    }

    private Notification convertToModel(NotificationEntity entity) {
        Notification notification = new Notification();

        notification.setId(entity.getId());
        notification.setUserId(entity.getUserId());
        notification.setTitle(entity.getTitle());
        notification.setMessage(entity.getMessage());
        notification.setType(NotificationType.valueOf(entity.getType()));
        notification.setReferenceType(entity.getReferenceType());
        notification.setReferenceId(entity.getReferenceId());
        notification.setRead(entity.isRead());
        notification.setCreatedAt(entity.getCreatedAt());

        return notification;
    }
}