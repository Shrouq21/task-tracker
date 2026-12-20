package com.shrouq;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[]args) throws IOException {
        TaskRepository t =new TaskRepository();
        switch(args[0]){
            case "add":
                t.add(args[1]);
                break;
            case "findById":
                System.out.println( t.findById(Integer.parseInt(args[1])));
                break;
            case "update":
                t.updateDesc(Integer.parseInt(args[1]),args[2]);
                break;
            case "mark-in-progress":
               t.updateStatus(Integer.parseInt(args[1]),TaskStatus.IN_PROGRESS);
               break;
            case "mark-done":
                t.updateStatus(Integer.parseInt(args[1]),TaskStatus.DONE);
                break;
            case "mark-todo":
                t.updateStatus(Integer.parseInt(args[1]),TaskStatus.TODO);
                break;
            case "list":
                List<Task>task;
                if(args.length>1){
                   task = t.findByStatus(TaskStatus.valueOf(args[1].toUpperCase()));}
                else {
                    task = t.findAll();
                }
                for (Task x : task) System.out.println(x);
                break;
            case "delete":
                t.delete(Integer.parseInt(args[1]));
                break;


        }
}


        }


