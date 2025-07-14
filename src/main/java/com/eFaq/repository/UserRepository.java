package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	Page<User> findByFirstName(String firstName, Pageable pageable);

	Page<User> findByLastName(String lastName, Pageable pageable);

	Page<User> findByEmail(String email, Pageable pageable);

	Page<User> findByFirstNameAndLastName(String firstName, String lastName, Pageable pageable);

	Page<User> findByFirstNameAndEmail(String firstName, String email, Pageable pageable);

	Page<User> findByLastNameAndEmail(String lastName, String email, Pageable pageable);

	Page<User> findByFirstNameAndLastNameAndEmail(String firstName, String lastName, String email, Pageable pageable);

	User findByEmail(String email);
}
