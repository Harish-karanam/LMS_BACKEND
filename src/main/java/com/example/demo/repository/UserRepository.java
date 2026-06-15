package com.example.demo.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByEmployeeCode(String employeeCode);

    boolean existsByEmail(String email);

    boolean existsByEmployeeCode(String employeeCode);
    
    User findTopByOrderByIdDesc();
    @Query("""
    	    SELECT u.employeeCode
    	    FROM User u
    	    WHERE u.employeeCode IS NOT NULL
    	    ORDER BY u.employeeCode DESC
    	    LIMIT 1
    	""")
    	String findLatestEmployeeCode();

	User findTopByEmployeeCodeIsNotNullOrderByEmployeeCodeDesc();
}