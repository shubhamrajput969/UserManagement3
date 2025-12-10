package it.nxtvision.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.nxtvision.model.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
