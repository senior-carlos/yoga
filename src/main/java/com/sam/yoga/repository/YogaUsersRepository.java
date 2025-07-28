package com.sam.yoga.repository;

import com.sam.yoga.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface YogaUsersRepository extends JpaRepository<User, Long> {

//    @Query("SELECT u FROM User u WHERE u.email = :encryptedEmail")
    Optional<User> findByEmail(String email);

    @Query("DELETE FROM User u WHERE u.email = :email")
    @Modifying
    @Transactional
    int deleteUserByEmail(@Param("email") String email);


}
