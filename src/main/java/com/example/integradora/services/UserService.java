package com.example.integradora.services;

import com.example.integradora.models.User;
import com.example.integradora.structures.SinglyLinkedList;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private SinglyLinkedList<User> users = new SinglyLinkedList<>();
    private int nextId = 1;

    // POST /api/users
    public User createUser(String name, String email) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("nombre no puede estar vacio");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("email no puede estar vacio");
        }

        User user = new User(nextId++, name, email);
        users.addLast(user);
        return user;
    }

    // GET /api/users
    public User[] getAllUsers() {
        Object[] raw = users.toArray();
        User[] result = new User[raw.length];
        for (int i = 0; i < raw.length; i++) {
            result[i] = (User) raw[i];
        }
        return result;
    }

    // GET /api/users/{id}
    public User findById(int id) {
        return users.findFirst(u -> u.getId() == id);
    }
}
