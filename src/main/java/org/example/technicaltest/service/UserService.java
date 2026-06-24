package org.example.technicaltest.service;

import org.example.technicaltest.model.Role;
import org.example.technicaltest.entity.User;
import org.example.technicaltest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public void initUsers() {
        if (!userRepository.existsByName("admin")) {
            User admin = new User();
            admin.setName("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ROLE_ADMIN);

            userRepository.save(admin);
        }

        if (!userRepository.existsByName("staff")) {
            User staff = new User();
            staff.setName("staff");
            staff.setPassword(passwordEncoder.encode("staff123"));
            staff.setRole(Role.ROLE_STAFF);

            userRepository.save(staff);
        }
    }

    public String addUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "Thêm user thành công";
    }
}
