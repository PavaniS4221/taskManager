package com.example.demo.controllers;

import com.example.demo.DTO.CreateTaskDTO;
import com.example.demo.entities.TaskEntity;

import com.example.demo.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;

    }

    @GetMapping(" ")
    public ResponseEntity<List<TaskEntity>> getTasks(){
        var tasks=taskService.getTasks();
        return ResponseEntity.ok(tasks);

    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskEntity> getTaskById(int id){
        var tasks=taskService.getTaskById(id);
        if(tasks==null){
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("")
    public ResponseEntity<TaskEntity> addTask(@RequestBody  CreateTaskDTO body){
        var task=taskService.addTask(body.getTitle(),body.getDescription(),body.getDescription());
        return ResponseEntity.ok(task);
    }
}
