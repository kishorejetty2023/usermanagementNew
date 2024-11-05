package com.java.user.management.controller;

import com.java.user.management.service.UserService;
import com.java.user.management.vo.UserRequest;
import com.java.user.management.vo.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;

@WebMvcTest(UserController.class)
public class UserControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    
    public void getUsersByIdReturnUserDetails(){
        int Id =1;
        //when(userService.getUserById(Id)).thenReturn(getUserResponse());
        
    }

//    private ResponseEntity<UserResponse> getUserResponse() {
//        UserResponse response = UserResponse.builder().userId("123").build();
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }

}
