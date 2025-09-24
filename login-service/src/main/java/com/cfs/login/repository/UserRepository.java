package com.cfs.login.repository;

import com.cfs.login.model.User;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // You can define custom queries if needed
    boolean existsByUsername(String username);
    /*
    @Query("SELECT u.rights FROM User u WHERE u.username = :username")
	List<String> findRightsByUsername(String username);
    */
    @Query("SELECT ur.screenId FROM UserRights ur WHERE ur.username = :username")
    List<String> findRightsByUsername(@Param("username") String username);

    // Custom query to fetch a user by username
    @Query("SELECT u FROM User u WHERE u.username = ?1")
    User findByUsername(String username);

    // Custom query to fetch roles by username
    @Query("SELECT u.roles FROM User u WHERE u.username = ?1")
    String getRolesByUsername(String username);

}
