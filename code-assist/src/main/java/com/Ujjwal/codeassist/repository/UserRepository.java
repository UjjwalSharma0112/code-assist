package com.Ujjwal.codeassist.repository;

import com.Ujjwal.codeassist.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
