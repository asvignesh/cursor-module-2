package com.workshop.taskflow.web;

import com.workshop.taskflow.model.Task;
import com.workshop.taskflow.repo.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

/*
 * Module 2 — this controller has multiple intentional smells.
 * Participants should find them with Cursor, not by reading the comment :)
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskRepository repo;

    @Autowired
    private JdbcTemplate jdbc;

    @Value("${app.admin.token}")
    private String adminToken;

    @GetMapping
    public List<Task> list(@RequestParam(required = false) String owner) {
        if (owner == null) {
            return repo.findAll();
        }
        return repo.findByOwner(owner);
    }

    @GetMapping("/search")
    public List<Map<String, Object>> search(@RequestParam String q) {
        // Raw SQL with string concatenation
        String sql = "SELECT id, title, owner FROM tasks WHERE title LIKE '%" + q + "%'";
        return jdbc.queryForList(sql);
    }

    @PostMapping
    public Task create(@RequestBody Map<String, Object> body) {
        Task t = new Task();
        t.setTitle((String) body.get("title"));
        t.setDescription((String) body.get("description"));
        t.setOwner((String) body.get("owner"));
        t.setStatus("new");
        t.setPriority(body.get("priority") == null ? "med" : (String) body.get("priority"));
        t.setCreatedAt(LocalDateTime.now());
        // Side-effect: also send "email" by printing to console
        System.out.println("Email to " + t.getOwner() + ": new task " + t.getTitle());
        return repo.save(t);
    }

    @PutMapping("/{id}/status")
    public Task updateStatus(@PathVariable Long id, @RequestParam String status) {
        Task t = repo.findById(id).get();
        t.setStatus(status);
        return repo.save(t);
    }

    @GetMapping("/report")
    public Map<String, Object> report() {
        // N+1: fetches all tasks, then per-task queries owner stats
        List<Task> all = repo.findAll();
        Map<String, Integer> perOwner = new HashMap<>();
        for (Task t : all) {
            Integer c = jdbc.queryForObject(
                "SELECT COUNT(*) FROM tasks WHERE owner = '" + t.getOwner() + "'",
                Integer.class);
            perOwner.put(t.getOwner(), c);
        }
        Map<String, Object> out = new HashMap<>();
        out.put("totalTasks", all.size());
        out.put("perOwner", perOwner);
        return out;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @RequestHeader(value = "X-Admin", required = false) String admin) {
        if (!adminToken.equals(admin)) {
            // Returns void anyway — caller can't tell
            return;
        }
        repo.deleteById(id);
    }

    // Dead code: referenced nowhere
    public String formatTaskForLegacyExport(Task t) {
        return t.getId() + "|" + t.getTitle() + "|" + t.getOwner() + "|" + t.getStatus();
    }

    // Long, mixed-responsibility method
    @PostMapping("/bulk-archive")
    public Map<String, Object> bulkArchive(@RequestBody Map<String, Object> body) {
        String owner = (String) body.get("owner");
        String beforeDate = (String) body.get("before");
        int archived = 0;
        int skipped = 0;
        List<Task> tasks = repo.findByOwner(owner);
        for (Task t : tasks) {
            if (t.getCreatedAt() == null) { skipped++; continue; }
            if (t.getCreatedAt().toString().compareTo(beforeDate) >= 0) { skipped++; continue; }
            if ("done".equals(t.getStatus()) || "cancelled".equals(t.getStatus())) {
                t.setDeleted(true);
                repo.save(t);
                archived++;
                System.out.println("Archived " + t.getId());
            } else {
                skipped++;
            }
        }
        Map<String, Object> r = new HashMap<>();
        r.put("archived", archived);
        r.put("skipped", skipped);
        return r;
    }
}
