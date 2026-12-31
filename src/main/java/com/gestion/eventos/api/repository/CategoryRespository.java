package com.gestion.eventos.api.repository;

import com.gestion.eventos.api.domain.Category;
import com.gestion.eventos.api.domain.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRespository extends JpaRepository<Category, Long>{

     Optional<User.Category> findByName(String name);
     boolean existsByName(String name);
}
