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
    public void testGettersAndSetters() {
        Task task = new Task();

        // Test ID
        task.setId(1L);
        assertEquals(1L, task.getId());

        // Test Title
        task.setTitle("Test Title");
        assertEquals("Test Title", task.getTitle());

        // Test Description
        task.setDescription("Test Description");
        assertEquals("Test Description", task.getDescription());

        // Test Status
        task.setStatus("new");
        assertEquals("new", task.getStatus());

        // Test Owner
        task.setOwner("testUser");
        assertEquals("testUser", task.getOwner());

        // Test Priority
        task.setPriority("high");
        assertEquals("high", task.getPriority());

        // Test DueAt
        LocalDateTime now = LocalDateTime.now();
        task.setDueAt(now);
        assertEquals(now, task.getDueAt());

        // Test CreatedAt
        LocalDateTime past = LocalDateTime.of(2023, 1, 1, 12, 0);
        task.setCreatedAt(past);
        assertEquals(past, task.getCreatedAt());

        // Test Deleted
        task.setDeleted(true);
        assertTrue(task.isDeleted());
    }

    @Test
    public void testAllFieldsInitialization() {
        LocalDateTime now = LocalDateTime.now();
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Test Task");
        task.setDescription("Test Description");
        task.setStatus("doing");
        task.setOwner("user123");
        task.setPriority("p0");
        task.setDueAt(now);
        task.setCreatedAt(now);
        task.setDeleted(false);

        assertEquals(1L, task.getId());
        assertEquals("Test Task", task.getTitle());
        assertEquals("Test Description", task.getDescription());
        assertEquals("doing", task.getStatus());
        assertEquals("user123", task.getOwner());
        assertEquals("p0", task.getPriority());
        assertEquals(now, task.getDueAt());
        assertEquals(now, task.getCreatedAt());
        assertFalse(task.isDeleted());
    }
}