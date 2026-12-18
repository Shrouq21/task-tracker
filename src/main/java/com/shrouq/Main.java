package com.shrouq;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
TaskRepository t=new TaskRepository();
Task task1=t.add("finish database homework");
Task task2=t.add("finish java project");
        t.updateStatus(task1.getId(),TaskStatus.DONE);
        System.out.println(t.findAll());

        System.out.println("***************************");

t.updateDesc(task1.getId(),"buy milk");
Task task3=t.add("study dsa");
        System.out.println(t.findAll());

        System.out.println("*********************");
t.delete(task2.getId());
System.out.println(t.findAll());
        System.out.println("***************************");
t.add("write the email");
        System.out.println(t.findAll());

        try {
              t.delete(99);
        }catch(TaskNotFoundException e){
            System.out.println(e.getMessage());
        }

    System.out.println(t.findByStatus(TaskStatus.DONE));
        }
    }

