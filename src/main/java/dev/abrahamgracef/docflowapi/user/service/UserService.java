package dev.abrahamgracef.docflowapi.user.service;

import dev.abrahamgracef.docflowapi.exception.EmailAlreadyExistsException;
import dev.abrahamgracef.docflowapi.user.dto.RegisterRequest;
import dev.abrahamgracef.docflowapi.user.entity.User;
import dev.abrahamgracef.docflowapi.user.mapper.UserMapper;
import dev.abrahamgracef.docflowapi.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor()

public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists."
            );
        }

        String encodedPassword =
                passwordEncoder.encode(request.password());

        User user = userMapper.toEntity(
                request,
                encodedPassword
        );

        userRepository.save(user);
    }
}
