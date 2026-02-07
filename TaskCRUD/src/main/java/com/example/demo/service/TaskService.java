package com.example.demo.service;
import com.example.demo.annotation.SecuredTask;
import com.example.demo.client.userClient;
import com.example.demo.dto.*;
import com.example.demo.entity.ItemDetailsEntity;
import com.example.demo.entity.ItemEntity;
import com.example.demo.exception.TaskAlreadyExist;
import com.example.demo.exception.TaskNotFounded;
import com.example.demo.repo.TaskRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TaskService {
    private final userClient userclient;
    private final TaskRepo taskRepo;
    @Autowired
    private HttpServletRequest request;

    public TaskService(userClient userClient, TaskRepo taskRepo) {
        this.userclient = userClient;
        this.taskRepo = taskRepo;
    }

    @SecuredTask
    public ItemCreateResponse createTask(itemRequest itemrequest, String token) throws TaskAlreadyExist {
        Long verifiedUserId = (Long) request.getAttribute("verifiedUserId");
        if (taskRepo.findByTitleAndUserId(itemrequest.title(), verifiedUserId).isPresent()) {
            throw new TaskAlreadyExist("Task already exists in your list");
        }
        ItemEntity itemEntity = new ItemEntity();
        ItemDetailsEntity itemDetailsEntity = new ItemDetailsEntity();
        itemEntity.setTitle(itemrequest.title());
        itemEntity.setUserId(itemrequest.userId());
        itemDetailsEntity.setDescription(itemrequest.description());
        itemDetailsEntity.setPriority(itemrequest.priority());
        itemDetailsEntity.setStatus(itemrequest.status());
        itemEntity.setItemDetails(itemDetailsEntity);
        taskRepo.save(itemEntity);
        return new ItemCreateResponse(itemEntity.getTitle(), itemEntity.getItemDetails().getCreatedAt());


    }

    @SecuredTask
    public ItemDetailsResponse GetTask(long id, String token) throws TaskNotFounded {
        Long verifiedUserId = (Long) request.getAttribute("verifiedUserId");
        return taskRepo.findById(id)
                .filter(task -> task.getUserId().equals(verifiedUserId))
                .map(task -> new ItemDetailsResponse(
                        task.getTitle(),
                        task.getItemDetails().getDescription(),
                        task.getItemDetails().getPriority(),
                        task.getItemDetails().getStatus()
                ))
                .orElseThrow(() -> new TaskNotFounded("Task with ID " + id + " not found"));
    }

    @SecuredTask
    @Transactional
    public String deleteTask(long id, String authorization) {
        Long verifiedUserId = (Long) request.getAttribute("verifiedUserId");
        ItemEntity itemEntity = taskRepo.findById(id)
                .filter(task -> task.getUserId().equals(verifiedUserId))
                .orElseThrow(() -> new TaskNotFounded("Task with ID " + id + " not found"));
        String title = itemEntity.getTitle();

        taskRepo.delete(itemEntity);
        return title;


    }

    @SecuredTask
    public String updateTask(long id, String authorization, itemRequest itemRequest) {
        Long verifiedUserId = (Long) request.getAttribute("verifiedUserId");
        ItemEntity itemEntity = taskRepo.findById(id)
                .filter(task -> task.getUserId().equals(verifiedUserId))
                .orElseThrow(() -> new TaskNotFounded("Task with ID " + id + " not found"));
        itemEntity.setTitle(itemRequest.title());
        itemEntity.setUserId(itemRequest.userId());
        ItemDetailsEntity itemDetailsEntity = new ItemDetailsEntity();
        itemDetailsEntity.setDescription(itemRequest.description());
        itemDetailsEntity.setPriority(itemRequest.priority());
        itemDetailsEntity.setStatus(itemRequest.status());
        itemEntity.setItemDetails(itemDetailsEntity);
        taskRepo.save(itemEntity);
        return itemEntity.getTitle();
    }
}
