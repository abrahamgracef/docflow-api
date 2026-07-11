package dev.abrahamgracef.docflowapi.user.mapper;


import dev.abrahamgracef.docflowapi.user.dto.RegisterRequest;
import dev.abrahamgracef.docflowapi.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(RegisterRequest registerRequest,String encodedPassword) {
        return User.builder()
                .firstName(registerRequest.firstName())
                .lastName(registerRequest.lastName())
                .email(registerRequest.email())
                .password(encodedPassword)
                .build();
    }
}
