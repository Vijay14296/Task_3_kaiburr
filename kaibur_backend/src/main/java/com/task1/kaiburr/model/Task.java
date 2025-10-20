package com.task1.kaiburr.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Tasks")
public class Task {
    @Id
    private String id;
    private String name;
    private String owner;
    private String command;
    private List<TaskExecution> taskExecutions;

    public Task() {
        this.taskExecutions = new ArrayList<>();
    }

    public Task(String name, String owner, String command, List<TaskExecution> taskExecutions) {
        this.name = name;
        this.owner = owner;
        this.command = command;
        this.taskExecutions = taskExecutions != null ? taskExecutions : new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getOwner() {
        return owner;
    }

    public String getCommand() {
        return command;
    }

    public List<TaskExecution> getTaskExecutions() {
        return taskExecutions;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setTaskExecutions(List<TaskExecution> taskExecutions) {
        this.taskExecutions = taskExecutions != null ? taskExecutions : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ",name='" + name + '\'' +
                ",owner='" + owner + '\'' +
                ",command='" + command + '\'' +
                ",taskExecutions='" + taskExecutions +
                '}';
    }

}
