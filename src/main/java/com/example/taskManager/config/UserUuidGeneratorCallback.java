package com.example.taskManager.config;

import com.example.taskManager.entity.User;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertCallback;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class UserUuidGeneratorCallback implements BeforeConvertCallback<User> {

    @Override
    public User onBeforeConvert(User user, String collection) {

        if (user.getId() == null) {
            user.setId(UUID.randomUUID());
        }

        return user;
    }
}
