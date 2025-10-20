package com.task1.kaiburr.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.task1.kaiburr.model.Task;
import com.task1.kaiburr.model.TaskExecution;
import com.task1.kaiburr.repository.TaskRepository;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public Optional<Task> getTaskById(String id) {
        return repository.findById(id);
    }

    public Task saveTask(Task task) {
        validateCommand(task.getCommand());
        if (task.getTaskExecutions() == null) {
            task.setTaskExecutions(new ArrayList<>());
        }
        return repository.save(task);
    }

    public void deleteTask(String id) {
        repository.deleteById(id);
    }

    public List<Task> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public TaskExecution runTaskCommand(Task task) throws Exception {
        validateCommand(task.getCommand());
        Date startTime = new Date();
        String os = System.getProperty("os.name").toLowerCase();
        ProcessBuilder pb;
        if (os.contains("win")) {
            pb = new ProcessBuilder("cmd.exe", "/c", task.getCommand());
        } else {
            pb = new ProcessBuilder("bash", "-c", task.getCommand());
        }
        Process process = pb.start();

        // Read stdout
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
        }

        // Optional: read stderr too
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append("ERROR: ").append(line).append("\n");
            }
        }

        process.waitFor();

        Date endTime = new Date();
        String finalOutput = output.toString().trim();
        TaskExecution execution = new TaskExecution(startTime, endTime, finalOutput);
        task.getTaskExecutions().add(execution);
        repository.save(task);
        return execution;

    }

    private void validateCommand(String command) {
        if (command == null || command.isBlank()) {
            throw new IllegalArgumentException("Command cannot be empty");
        }
        String lower = command.toLowerCase();
        if (lower.contains("rm -rf") || lower.contains(":(){:|:&}")) {
            throw new IllegalArgumentException("Unsafe commands detected");
        }
    }

}
