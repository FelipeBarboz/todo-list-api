package br.com.FelipeBarboz.todolist.service;

import br.com.FelipeBarboz.todolist.model.User;
import br.com.FelipeBarboz.todolist.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User findUserById(UUID id){
        return findUserOrThrow(id);
    }

    public User createUser(String name, String password, String email){
        String passwordHash = passwordEncoder.encode(password);

        User user = new User(
                UUID.randomUUID(),
                name,
                passwordHash,
                email,
                LocalDateTime.now()
        );
        return userRepository.save(user);
    }

    @Transactional
    public User updateName(UUID id, String newName){
        User user = findUserOrThrow(id);

        user.changeName(newName);
        return user;
    }

    @Transactional
    public User updatePassword(UUID id, String newPassword){
        User user = findUserOrThrow(id);

        String password = passwordEncoder.encode(newPassword);
        user.changePassword(password);
        return user;
    }

    @Transactional
    public User updateEmail(UUID id, String newEmail){
        User user = findUserOrThrow(id);

        user.changeEmail(newEmail);
        return user;
    }

    public void deleteUser(UUID id){
        User user = findUserOrThrow(id);
        userRepository.delete(user);
    }

    private User findUserOrThrow(UUID id){
        if (id == null){
            throw new RuntimeException("Id can't be null");
        }

        return userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User not found"));
    }
}
