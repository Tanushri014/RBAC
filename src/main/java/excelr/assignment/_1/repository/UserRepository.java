package excelr.assignment._1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import excelr.assignment._1.entity.Admin;



@Repository
public interface UserRepository extends JpaRepository<Admin, Integer>{
	Optional<Admin> findByUserName(String string);
}

