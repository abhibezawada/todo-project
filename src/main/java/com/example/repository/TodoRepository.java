package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
