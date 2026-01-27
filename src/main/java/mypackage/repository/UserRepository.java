package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.model.Users;


public interface UserRepository extends JpaRepository<Users, Integer>{

}
