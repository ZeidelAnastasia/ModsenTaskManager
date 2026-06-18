package com.example.taskManager.config;

import com.example.taskManager.entity.User;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertCallback;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class UserUuidGeneratorCallback implements BeforeConvertCallback<User> {

    @Override
    public User onBeforeConvert(User user, String collection) {
        // Если ID еще нет — это создание нового документа
        if (user.getId() == null) {
            user.setId(UUID.randomUUID());
        }
        // Если ID уже есть — это обновление существующего, ничего не меняем
        return user;
    }
}
