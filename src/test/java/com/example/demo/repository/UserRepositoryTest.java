package com.example.demo.repository;

import com.example.demo.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
@ExtendWith(MockitoExtension.class)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void UserRepository_AddUser_Success() {
        User user = new User("Darpan", "darpan.k@gmail.com", "Darpan");
        User saved = userRepository.save(user);

        Optional<User> found = userRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals(saved.getEmail(), found.get().getEmail());
        assertEquals(saved.getId(), found.get().getId());
    }

    @Test
    public void UserRepository_UpdateUser_Success() {
        User user = new User("Darpan", "darpan.k@gmail.com", "Darpan");
        User saved = userRepository.save(user);

        saved.setUsername("Darpan updated");
        saved.setEmail("darpan.k.updated@gmail.com");

        User savedUpdated = userRepository.save(saved);

        Optional<User> foundUpdatedSaved = userRepository.findById(savedUpdated.getId());
        assertTrue(foundUpdatedSaved.isPresent());
        assertNotEquals("darpan.k@gmail.com", foundUpdatedSaved.get().getEmail());
        assertNotEquals("Darpan", foundUpdatedSaved.get().getUsername());
        assertEquals(saved.getId(), foundUpdatedSaved.get().getId());
    }

    @Test
    public void UserRepository_DeleteUser_Success() {
        User user = new User("Darpan", "darpan.k@gmail.com", "Darpan");
        User saved = userRepository.save(user);

        userRepository.delete(saved);

        Optional<User> found = userRepository.findById(saved.getId());
        assertFalse(found.isPresent());
    }

    @Test
    public void UserRepository_GetAllUser_Success() {
        User user = new User( "Darpan", "darpan.k@gmail.com", "Darpan");
        User user2 = new User("Darpan2", "darpan2.k@gmail.com", "Darpan");
        userRepository.saveAll(List.of(user, user2));

        List<User> found = userRepository.findAll();
        assertEquals(2, found.size());
        assertEquals(user.getUsername(), found.get(0).getUsername());
        assertEquals(user2.getUsername(), found.get(1).getUsername());
    }

    @Test
    public void UserRepository_FindUserById_Success() {
        User user = new User("Darpan", "darpan.k@gmail.com", "Darpan");
        User saved = userRepository.save(user);
        Optional<User> found = userRepository.findByEmail(saved.getEmail());
        assertTrue(found.isPresent());
        assertEquals(saved.getEmail(), found.get().getEmail());
        assertEquals(saved.getId(), found.get().getId());
    }
}
