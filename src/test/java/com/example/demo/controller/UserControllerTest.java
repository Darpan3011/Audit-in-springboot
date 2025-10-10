package com.example.demo.controller;

import com.example.demo.config.JwtService;
import com.example.demo.config.SecurityConfig;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.mapping.JpaMetamodelMappingContext;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = UserController.class,  excludeAutoConfiguration = {
        HibernateJpaAutoConfiguration.class,
        JpaRepositoriesAutoConfiguration.class
})
@Import(SecurityConfig.class)
@AutoConfigureMockMvc(addFilters = false)
@MockBean(JpaMetamodelMappingContext.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean // Add this line to provide a mock for JwtService
    private JwtService jwtService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    private User user;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void createUser() {
        user = new User(1, "Darpan", "d.k@gmail.com", "Darpan");
    }

    @Test
    public void UserController_GetAllUsers_Success() throws Exception {
        User user1 = new User(2, "Darpan2", "d.k.2@gmail.com", "Darpan");

        when(userService.getAllUsers()).thenReturn(List.of(user, user1));

        mockMvc.perform(get("/users")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("Darpan"))
                .andExpect(jsonPath("$[0].email").value("d.k@gmail.com"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].username").value("Darpan2"))
                .andExpect(jsonPath("$[1].email").value("d.k.2@gmail.com"));
    }

    @Test
    public void UserController_GetAllUsers_Fail() throws Exception {
        when(userService.getAllUsers()).thenThrow(EntityNotFoundException.class);
        mockMvc.perform(get("/users").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void UserController_GetUserByUserId_Success() throws Exception {
        when(userService.getUserById(1)).thenReturn(user);
        mockMvc.perform(get("/users/1").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("Darpan"))
                .andExpect(jsonPath("$.email").value("d.k@gmail.com"));
    }

    @Test
    public void UserController_GetUserByUserId_Fail() throws Exception {
        when(userService.getUserById(1)).thenThrow(EntityNotFoundException.class);
        mockMvc.perform(get("/users/1").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    public void UserController_UpdateUser_Success() throws Exception {
        User updatedUser = new User(1, "Darpan (Updated)", "d.k.updated@gmail.com", "new_pass");
        when(userService.updateUser(any(User.class))).thenReturn(updatedUser);
        mockMvc.perform(put("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedUser)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("Darpan (Updated)"))
                .andExpect(jsonPath("$.email").value("d.k.updated@gmail.com"));
    }

    @Test
    public void UserController_UpdateUser_Fail() throws Exception {
        when(userService.updateUser(any(User.class))).thenThrow(EntityNotFoundException.class);
        mockMvc.perform(put("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void UserController_DeleteUser_Success() throws Exception {
        doNothing().when(userService).deleteUser(any(Integer.class));

        mockMvc.perform(delete("/users/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()); // Correct status code for successful deletion
    }

    @Test
    public void UserController_DeleteUser_NotFound() throws Exception {
        doThrow(new EntityNotFoundException()).when(userService).deleteUser(any(Integer.class));

        mockMvc.perform(delete("/users/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
