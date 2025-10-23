package com.tekpyramid.BookMyDoctor.Service.Admin;

import com.tekpyramid.BookMyDoctor.Entity.Admin;
import com.tekpyramid.BookMyDoctor.Repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    @Override
    public String signup(Admin admin) {
        Optional<Admin> existingAdmin = adminRepository.findByUsername(admin.getUsername());
        if (existingAdmin.isPresent()) {
            return "Username already registered!";
        }

        adminRepository.save(admin);
        return "Admin signup successful!";
    }

    @Override
    public String login(String username, String password) {

            Optional<Admin> adminOpt = adminRepository.findByUsername(username);
            if (adminOpt.isEmpty()) {
                return "Username not registered!";
            }

            Admin admin = adminOpt.get();
            if (admin.getPassword().equals(password)) {
                return "Login successful!";
            } else {
                return "Incorrect password!";
            }
    }
}
