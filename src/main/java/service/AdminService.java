package service;

import service.*;
import java.util.List;

public interface AdminService {
    List<Admin> findAll();
    Admin findById(Long id);
    Admin save(Admin admin);
    Admin update(Long id, Admin admin);
    void delete(Long id);
}