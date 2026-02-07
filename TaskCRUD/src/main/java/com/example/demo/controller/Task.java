package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.exception.TaskAlreadyExist;
import com.example.demo.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @PutMapping("/task")
    ResponseEntity<ApiResponse<String>> UpdateTask(
            @RequestParam long id,  @RequestHeader ("Authorization") String authorization, @RequestBody itemRequest itemrequest
    )
    {
        String title=taskService.updateTask(id,authorization,itemrequest);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Task updated success",title));
    }


}
