package com.shrouq;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TaskRepository {
    private int nextId = 1;
    private Map<Integer, Task> mp;

    public TaskRepository() {
        mp = new TreeMap<>();
    }

    public Task add(String desc) {
        Task t = new Task(nextId, desc);
        mp.put(nextId++, t);
        return t;
    }

    public Task findById(int id) {
        if (!mp.containsKey(id)) throw new TaskNotFoundException(id);
        return mp.get(id);
    }

    public void updateDesc(int id, String desc) {
        findById(id).setDescription(desc);
    }

    public void updateStatus(int id, TaskStatus status) {
        findById(id).setStatus(status);
    }

    public void delete(int id) {
        if (mp.remove(id) == null) throw new TaskNotFoundException(id);
        //remove and check
    }

    public List<Task> findAll() {
        List<Task> tasks = new ArrayList<>(mp.values());
        return tasks;
    }

    public List<Task> findByStatus(TaskStatus status) {
        List<Task> tasks = new ArrayList<>();
        for (Task t : mp.values()) {
            if (t.getStatus() == status) {
                tasks.add(t);
            }
        }
        return tasks;
    }

    public String toJson() {
        int cnt=0;
        StringBuilder sb = new StringBuilder();
        sb.append(
                """
                        {
                        "nextId":%d,
                        "tasks":[         
                        
                        """.formatted(nextId));

        for (Task t : mp.values()) {
            if(cnt!=0)sb.append(",");
            sb.append(t.toJson());
            ++cnt;

        }
        sb.append("]}");
        return sb.toString();
    }
public void save() throws IOException {
    Files.writeString(Path.of("tasks.json"),toJson());
}

public void load() throws IOException {
}



}
