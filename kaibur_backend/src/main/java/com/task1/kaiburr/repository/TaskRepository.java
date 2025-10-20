package com.task1.kaiburr.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.task1.kaiburr.model.Task;

@Repository

public interface TaskRepository extends MongoRepository<Task, String> {

    List<Task> findByNameContainingIgnoreCase(String name);

}
