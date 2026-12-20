package com.shrouq;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TaskRepository {
    private int nextId = 1;
    private Map<Integer, Task> mp;

    public TaskRepository() throws IOException {
        mp = new TreeMap<>();
        load();
    }

    public Task add(String desc) throws IOException {
      //  load();
        Task t = new Task(nextId, desc);
        mp.put(nextId++, t);
        save();
        return t;
    }

    public Task findById(int id) throws IOException {
       // load();
        if (!mp.containsKey(id)) throw new TaskNotFoundException(id);
        return mp.get(id);
    }

    public void updateDesc(int id, String desc) throws IOException {
       // load();
        findById(id).setDescription(desc);
        save();
    }

    public void updateStatus(int id, TaskStatus status) throws IOException {
      //  load();
        findById(id).setStatus(status);
        save();
    }

    public void delete(int id) throws IOException {
      //  load();
        if (mp.remove(id) == null) throw new TaskNotFoundException(id);
        save();
        //remove and check
    }

    public List<Task> findAll() throws IOException {
      //  load();
        List<Task> tasks = new ArrayList<>(mp.values());
        return tasks;
    }

    public List<Task> findByStatus(TaskStatus status) throws IOException {
       // load();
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
      //  load();
    Files.writeString(Path.of("tasks.json"),toJson());
}

public void load() throws IOException {
    String data;
    if(Files.exists(Path.of("tasks.json"))){
        data=Files.readString(Path.of("tasks.json"));
        int start=data.indexOf("\"nextId\"");
        int end=data.indexOf(":",start)+1;
        int newLine=data.indexOf("\n",start);
        int nextId=Integer.parseInt(data.substring(end,data.lastIndexOf(",",newLine)).trim());
        int startId=1;
        int pos=0;
        this.nextId=nextId;

        while(true) {
            int startid=data.indexOf("\"id\"",pos);
            if(startid==-1)break;
            int startDesc=data.indexOf("\"description\"",startid);
            int startStatus=data.indexOf("\"status\"",startid);
            int startCreatedAt=data.indexOf("\"createdAt\"",startid);
            int startUpdatedAt=data.indexOf("\"updatedAt\"",startid);
            int idLine=data.indexOf("\n",startid);
            int descLine=data.indexOf("\n",startDesc);
            int statusLine=data.indexOf("\n",startStatus);
            int createdAtLine=data.indexOf("\n",startCreatedAt);
            int updatedAtLine=data.indexOf("\n",startUpdatedAt);
            int id=Integer.parseInt(data.substring(data.indexOf(":",startid)+1,data.lastIndexOf(",",idLine)).trim());
            String desc=data.substring(data.indexOf(":",startDesc)+2,data.lastIndexOf("\"",descLine)).trim();
            String status=data.substring(data.indexOf(":",startStatus)+2,data.lastIndexOf("\"",statusLine)).trim();
            String createdAt=data.substring(data.indexOf(":",startCreatedAt)+2,data.lastIndexOf("\"",createdAtLine)).trim();
            int close=data.indexOf("}",startUpdatedAt);
            String updatedAt=data.substring(data.indexOf(":",startUpdatedAt)+2,data.lastIndexOf("\"",close)).trim();
//            System.out.println("""
//                       %d|%s|%s|%s|%s
//                        """.formatted(id,desc,status,createdAt,updatedAt));
           pos=startid+1;

            mp.put(id,new Task(id,desc,TaskStatus.valueOf(status),LocalDateTime.parse(createdAt),LocalDateTime.parse(updatedAt)));

        }
    }
}



}
