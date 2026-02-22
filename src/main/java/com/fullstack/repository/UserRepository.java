package com.fullstack.repository;

import com.fullstack.domain.UserRole;
import com.fullstack.model.Store;
import com.fullstack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {


    User findByEmail(String email);

    List<User> findByStore(Store store);
    List<User> findByBranchId(Long branchId);
}
