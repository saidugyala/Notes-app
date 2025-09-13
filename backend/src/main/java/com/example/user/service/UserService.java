package com.example.user.service;

import com.example.auth.dto.SignUpRequest;
import com.example.auth.dto.SignUpResponse;
import com.example.user.model.AppUser;
import com.example.user.model.Role;
import com.example.user.repo.AppUserRepository;
import com.example.user.repo.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class UserService {
    private final AppUserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;

    public SignUpResponse signup(SignUpRequest req){
        if(users.existsByEmail(req.email())) throw new IllegalArgumentException("Email already exists");
        Role role = roles.findByName(req.role()) .orElseThrow(() -> new IllegalArgumentException("Invalid role: " + req.role()));

        AppUser user = users.save(AppUser.builder()
                .name(req.name())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .role(role)                         // <-- single role
                .build());

        return new SignUpResponse(user.getId(), user.getName(), user.getEmail(), user.getRole().getName());
    }
}
