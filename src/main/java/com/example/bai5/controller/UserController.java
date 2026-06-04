package com.example.bai5.controller;

import com.example.bai5.model.dto.request.UpdateRoleRequest;
import com.example.bai5.model.dto.response.ApiDataResponse;
import com.example.bai5.model.entity.User;
import com.example.bai5.security.principal.UserPrincipal;
import com.example.bai5.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    @Secured({"ROLE_USER"})
    public ResponseEntity<ApiDataResponse<User>> getMe() {
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userPrincipal.getUser();
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "success",
                user,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}/role")
    @Secured({"ROLE_ADMIN"})
    public ResponseEntity<ApiDataResponse<User>> updateRole(@PathVariable Long id, @RequestBody UpdateRoleRequest role) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "success",
                userService.updateRole(id, role),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}