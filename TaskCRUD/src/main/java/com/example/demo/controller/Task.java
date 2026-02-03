package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.ItemDetailsResponse;
import com.example.demo.dto.itemRequest;
import com.example.demo.dto.ItemCreateResponse;
import com.example.demo.entity.ItemEntity;
import com.example.demo.exception.TaskAlreadyExist;
import com.example.demo.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class Task {
    private final TaskService taskService;

    public Task(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/task")
    public ResponseEntity<ApiResponse<ItemCreateResponse>> CreateTask(@RequestHeader ("Authorization") String authorization, @RequestBody itemRequest itemrequest) throws TaskAlreadyExist {
       ItemCreateResponse response  = taskService.createTask(itemrequest,authorization);
         return ResponseEntity.status(HttpStatus.CREATED).body(
                 ApiResponse.success("Task created successfully",response)
         );

    }
    @GetMapping("/task")
    ResponseEntity<ApiResponse<ItemDetailsResponse>> GetTask(
            @RequestHeader ("Authorization") String authorization,
            @RequestParam long id)
    {
     ItemDetailsResponse item  =taskService.GetTask(id,authorization);
       return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Your Task",item));
    }
    @DeleteMapping("/task")
    ResponseEntity<ApiResponse<String>> DeleteTask(@RequestParam long id,  @RequestHeader ("Authorization") String authorization)
    {
        String title=taskService.deleteTask(id,authorization);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Task deleted ",title));
    }





}
