package com.example.demo.repo;

import com.example.demo.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TaskRepo extends JpaRepository<ItemEntity, Integer> {
    Optional<ItemEntity> findByTitleAndUserId(String title, long id);
    Optional<ItemEntity> findById(long id);
}
