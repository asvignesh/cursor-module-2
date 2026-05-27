package com.workshop.taskflow.svc;

import com.workshop.taskflow.model.Task;
import com.workshop.taskflow.repo.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskMetricsService {

    @Autowired
    private TaskRepository repo;

    // Loads everything into memory — no streaming, no pagination
    public Map<String, Object> overdueByOwner() {
        List<Task> all = repo.findAll();
        Map<String, Integer> counts = new HashMap<>();
        for (Task t : all) {
            if (t.getDueAt() != null && t.getDueAt().isBefore(java.time.LocalDateTime.now())
                    && !"done".equals(t.getStatus())) {
                counts.merge(t.getOwner(), 1, Integer::sum);
            }
        }
        return Collections.singletonMap("overdue", counts);
    }

    // Unused, but tempting to keep
    public String label(int priorityScore) {
        if (priorityScore > 90) return "p0";
        if (priorityScore > 70) return "high";
        if (priorityScore > 40) return "med";
        if (priorityScore > 10) return "low";
        return "none";
    }
}
