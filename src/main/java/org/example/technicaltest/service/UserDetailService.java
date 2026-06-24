package org.example.technicaltest.service;

import org.example.technicaltest.model.CustomUserDetails;
import org.example.technicaltest.entity.User;
import org.example.technicaltest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userInfo = userRepository.findByName(username);
        if(userInfo.isPresent()) {
            return new CustomUserDetails(userInfo.get());
        }
        throw new UsernameNotFoundException(username + " not found");
    }

    public UserDetails loadUserById(Long id) {
        Optional<User> userInfo = userRepository.findById(Math.toIntExact(id));
        if(userInfo.isPresent()) {
            return new CustomUserDetails(userInfo.get());
        }
        throw new UsernameNotFoundException("user not found");
    }
}
