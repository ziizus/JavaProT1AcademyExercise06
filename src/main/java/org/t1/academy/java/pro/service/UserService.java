package org.t1.academy.java.pro.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.t1.academy.java.pro.dto.UserDto;
import org.t1.academy.java.pro.mapper.UserMapper;
import org.t1.academy.java.pro.model.User;
import org.t1.academy.java.pro.repository.UserRepository;

import java.util.List;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Transactional
    public UserDto createUser(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Пользователь с именем %s уже существует"
                    .formatted(username));
        }
        User user = new User();
        user.setUsername(username);
        return userMapper.toUserDto(userRepository.save(user));
    }

    public UserDto getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toUserDto)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с id: %d не обнаружен"
                        .formatted(id)));
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream().map(userMapper::toUserDto).toList();
    }

    public List<UserDto> searchUsers(String pattern) {
        return userRepository.searchByUsername(pattern).stream().map(userMapper::toUserDto).toList();
    }

    @Transactional
    public boolean deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    @Transactional
    public UserDto updateUser(UserDto userDto) {
        if (!userRepository.existsById(userDto.getId())) {
            throw new IllegalArgumentException("Пользователь с id %d не обнаружен".formatted(userDto.getId()));
        }
        User user = new User();
        userMapper.updateUserFromDto(userDto, user);
        return userMapper.toUserDto(userRepository.save(user));
    }
}