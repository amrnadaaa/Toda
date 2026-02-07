package com.example.demo.service;

import com.example.demo.client.userClient;
import com.example.demo.dto.ItemCreateResponse;
import com.example.demo.dto.ItemDetailsResponse;
import com.example.demo.dto.itemRequest;
import com.example.demo.entity.ItemDetailsEntity;
import com.example.demo.entity.ItemEntity;
import com.example.demo.exception.TaskAlreadyExist;
import com.example.demo.exception.TaskNotFounded;
import com.example.demo.repo.TaskRepo;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock
    private TaskRepo taskRepo;

    @Mock
    private userClient userClient;

    @Mock
    private HttpServletRequest request;

    @InjectMocks
    private TaskService taskService;
    private final Long verifiedUserId = 1L;
    @BeforeEach
    void setUp() {
        when(request.getAttribute("verifiedUserId")).thenReturn(verifiedUserId);
    }

    @Test
    void Should_createTask() throws TaskAlreadyExist {
        itemRequest req = new itemRequest("Task1", verifiedUserId, "desc", 1, "OPEN");

        when(taskRepo.findByTitleAndUserId(req.title(), verifiedUserId))
                .thenReturn(Optional.empty());

        ItemCreateResponse response = taskService.createTask(req, "token");

        assertNotNull(response);
        assertEquals(req.title(), response.title());
        verify(taskRepo).save(any(ItemEntity.class));
    }

    @Test
    void Should_getTask() throws TaskNotFounded {
        ItemEntity entity = new ItemEntity();
        entity.setUserId(verifiedUserId);
        entity.setTitle("Task1");
        ItemDetailsEntity details = new ItemDetailsEntity();
        details.setDescription("desc");
        details.setPriority(1);
        details.setStatus("OPEN");
        details.setCreatedAt(Date.from(LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant()));

        entity.setItemDetails(details);

        when(taskRepo.findById(1L)).thenReturn(Optional.of(entity));

        ItemDetailsResponse response = taskService.GetTask(1L, "token");

        assertNotNull(response);
        assertEquals("Task1", response.title());
    }

    @Test
    void Should_deleteTask() {
        ItemEntity entity = new ItemEntity();
        entity.setUserId(verifiedUserId);
        entity.setTitle("Task1");

        when(taskRepo.findById(1L)).thenReturn(Optional.of(entity));

        String title = taskService.deleteTask(1L, "token");

        assertEquals("Task1", title);
        verify(taskRepo).delete(entity);
    }

    @Test
    void Should_updateTask() {
        ItemEntity entity = new ItemEntity();
        entity.setUserId(verifiedUserId);
        entity.setTitle("OldTask");

        when(taskRepo.findById(1L)).thenReturn(Optional.of(entity));

        itemRequest updateReq = new itemRequest("NewTask", verifiedUserId, "new desc", 2, "DONE");

        String updatedTitle = taskService.updateTask(1L, "token", updateReq);

        assertEquals("NewTask", updatedTitle);
        verify(taskRepo).save(entity);
    }
    @Test
    void createTask_ShouldFail_WhenTaskAlreadyExists() {

        itemRequest req = new itemRequest("Test Task", 1L, "desc", 1, "OPEN");
        when(request.getAttribute("verifiedUserId")).thenReturn(1L);
        when(taskRepo.findByTitleAndUserId("Test Task", 1L))
                .thenReturn(Optional.of(new ItemEntity()));


        assertThrows(TaskAlreadyExist.class,
                () -> taskService.createTask(req, "fake-token"));
    }
}