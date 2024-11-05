package com.java.user.management.controller;

import com.java.user.management.service.UserService;
import com.java.user.management.util.JsonObjectUtils;
import com.java.user.management.vo.UserResponse;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @InjectMocks
    UserController userController;
    @Mock
    private UserService userService;

    @BeforeAll
    public static void setup(){

    }
    @Test
    public void testGetAllUsers(){

        when(userService.getAllUsers()).thenReturn(getAllUserResponse());
        ResponseEntity<List<UserResponse>> response = userController.getAllUsers();
        assertNotNull(response.getStatusCode());
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals("kishore87jetty@gmail.com",
                Objects.requireNonNull(response.getBody()).get(0).getEmailId());
        verify(userService, atLeastOnce()).getAllUsers();


    }

    public void getUserByID(){

    }
    @Test
    void testGetUserById() {
        int userId = 1;
        UserResponse userResponse = JsonObjectUtils.convertToObject(
                "data/UserResponse.json", UserResponse.class);

        when(userService.getUserById(userId)).thenReturn(
                ResponseEntity.ok(userResponse));

        ResponseEntity<UserResponse> response = userController.getUserById(Optional.of(userId));

        assertEquals(ResponseEntity.ok(userResponse), response);
        verify(userService, times(1)).getUserById(userId);
    }

    private ResponseEntity<List<UserResponse>> getAllUserResponse() {
        List<UserResponse> userResponseList = new ArrayList<>();
        userResponseList.add(JsonObjectUtils.convertToObject(
                "data/UserResponse.json", UserResponse.class));
        return new ResponseEntity<>(userResponseList, HttpStatus.OK);
    }
}
