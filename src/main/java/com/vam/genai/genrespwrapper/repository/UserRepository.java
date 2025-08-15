package com.vam.genai.genrespwrapper.repository;

import com.vam.genai.genrespwrapper.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findByDepartmentContainingIgnoreCase(String department, Pageable pageable);
    List<User> findByDepartmentContainingIgnoreCase(String department);
}