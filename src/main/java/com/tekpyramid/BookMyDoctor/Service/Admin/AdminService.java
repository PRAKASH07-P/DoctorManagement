package com.tekpyramid.BookMyDoctor.Service.Admin;

import com.tekpyramid.BookMyDoctor.Entity.Admin;

public interface AdminService {
    String signup(Admin admin);
    String login(String username, String password);
}
