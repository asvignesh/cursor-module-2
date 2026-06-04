package com.workshop.taskflow.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class TaskTest {

    @Test
    public void testDefaultConstructor() {
        Task task = new Task();
        assertNotNull(task);
    }

    @Test
    public void testGetAndSetId() {
        Task task = new Task();
        Long id = 1L;
        task.setId(id);
        assertEquals(id, task.getId());
    }

    @Test
    public void testGetAndSetTitle() {
        Task task = new Task();
        String title = "Test Title";
        task.setTitle(title);
        assertEquals(title, task.getTitle());
    }

    @Test
    public void testGetAndSetDescription() {
        Task task = new Task();
        String description = "Test Description";
        task.setDescription(description);
        assertEquals(description, task.getDescription());
    }

    @Test
    public void testGetAndSetStatus() {
        Task task = new Task();
        String status = "new";
        task.setStatus(status);
        assertEquals(status, task.getStatus());
    }

    @Test
    public void testGetAndSetOwner() {
        Task task = new Task();
        String owner = "testUser";
        task.setOwner(owner);
        assertEquals(owner, task.getOwner());
    }

    @Test
    public void testGetAndSetPriority() {
        Task task = new Task();
        String priority = "high";
        task.setPriority(priority);
        assertEquals(priority, task.getPriority());
    }

    @Test
    public void testGetAndSetDueAt() {
        Task task = new Task();
        LocalDateTime dueAt = LocalDateTime.now();
        task.setDueAt(dueAt);
        assertEquals(dueAt, task.getDueAt());
    }

    @Test
    public void testGetAndSetCreatedAt() {
        Task task = new Task();
        LocalDateTime createdAt = LocalDateTime.now();
        task.setCreatedAt(createdAt);
        assertEquals(createdAt, task.getCreatedAt());
    }

    @Test
    public void testGetAndSetDeleted() {
        Task task = new Task();
        task.setDeleted(true);
        assertTrue(task.isDeleted());
        
        task.setDeleted(false);
        assertFalse(task.isDeleted());
    }
}