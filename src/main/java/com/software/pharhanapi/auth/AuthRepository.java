package com.software.pharhanapi.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AuthRepository extends JpaRepository<student, Integer> {
    student findByEmail(String email);

}



