package com.tekpyramid.BookMyDoctor.Repository;

import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Integer> {
    Optional<Doctor> findByEmail(String email);
    Optional<Doctor> findByEmailAndPassword(String email, String password);

}
