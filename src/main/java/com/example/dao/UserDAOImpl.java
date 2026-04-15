package com.example.dao;

import com.example.dto.UserDTO;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserDAOImpl implements UserDAO {

    private final List<UserDTO> users = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public UserDAOImpl() {
        // Default users for testing login
        UserDTO admin = new UserDTO("admin", "admin123");
        admin.setId(idCounter.getAndIncrement());
        users.add(admin);

        UserDTO john = new UserDTO("john", "john123");
        john.setId(idCounter.getAndIncrement());
        users.add(john);
    }

    @Override
    public UserDTO save(UserDTO dto) {
        dto.setId(idCounter.getAndIncrement());
        users.add(dto);
        return dto;
    }

    @Override
    public UserDTO findById(Long id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<UserDTO> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                dto.setId(id);
                users.set(i, dto);
                return dto;
            }
        }
        return null;
    }

    @Override
    public boolean delete(Long id) {
        return users.removeIf(u -> u.getId().equals(id));
    }

    @Override
    public UserDTO findByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }
}