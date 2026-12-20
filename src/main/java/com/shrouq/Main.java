package com.shrouq;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void failMessage(String message){
        if(message.equals("No arguments")) System.out.println("Error: No command provided.\nUsage: task-cli <command> [arguments]\nCommands: add, update, delete, mark-done, mark-in-progress, mark-todo, list");
       else if(message.equals("Invalid command")) System.out.println("Error: Unknown command.");
        else if(message.equals("Invalid add arguments")) System.out.println("Usage: task-cli add \"<description>\"");
        else if(message.equals("Empty description")) System.out.println("Error: Task description cannot be empty.");
        else if(message.equals("Invalid update arguments")) System.out.println("Usage: task-cli update <id> \"<description>\"");
        else if(message.equals("Invalid delete arguments")) System.out.println("Usage: task-cli delete <id>");
        else if(message.equals("Invalid mark-done arguments"))System.out.println("Usage: task-cli mark-done <id>");
else if(message.equals("Invalid mark-in-progress arguments"))System.out.println("Usage: task-cli mark-in-progress <id>");
else if(message.equals("Invalid list arguments"))System.out.println("Usage: task-cli list [todo|in-progress|done]");
else if(message.equals("Invalid mark-todo arguments")) System.out.println("Usage: task-cli mark-todo <id>");
else if(message.equals("Invalid ID format")) System.out.println("Error: Task ID must be an integer.");
else if(message.equals("Invalid status")) System.out.println("Error: Invalid status. Expected todo, in-progress, or done.");
else if(message.equals("Task not found")) System.out.println("Error: Task not found.");
else if(message.equals("IOException")) System.out.println("Error: Unable to read or save tasks.");
else System.out.println("Error: Invalid input.");

    }
    public static void successMessage(String message){
        if(message.equals("add")) System.out.println("Task added successfully.");
        else if(message.equals("update")) System.out.println("Task updated successfully.");
        else if(message.equals("delete")) System.out.println("Task deleted successfully.");
        else if(message.equals("mark-done")) System.out.println("Task marked as done.");
        else if(message.equals("mark-in-progress")) System.out.println("Task marked as in progress.");
        else if(message.equals("mark-todo")) System.out.println("Task marked as todo.");
    }
    static void main(String[]args) {
        try {
            TaskRepository t = new TaskRepository();
            if (args.length == 0) {
                failMessage("No arguments");
                return;
            }
            switch (args[0]) {
                case "add":
                    if (args.length != 2) {
                        failMessage("Invalid add arguments");
                        return;
                    }
                    else if(args[1].isBlank()){
                        failMessage("Empty description");
                        return;
                    }
                    t.add(args[1]);
                    successMessage("add");
                    break;

                case "update":
                    if (args.length != 3 ) {
                        failMessage("Invalid update arguments");
                        return;
                    }
                    else if(args[2].isBlank()){
                        failMessage("Empty description");
                        return;
                    }
                    t.updateDesc(Integer.parseInt(args[1]), args[2]);
                    successMessage("update");
                    break;

                case "mark-in-progress":
                    if (args.length == 2) {
                        t.updateStatus(Integer.parseInt(args[1]), TaskStatus.IN_PROGRESS);
                        successMessage("mark-in-progress");
                    } else failMessage("Invalid mark-in-progress arguments");
                    break;


                case "mark-done":
                    if (args.length == 2) {
                        t.updateStatus(Integer.parseInt(args[1]), TaskStatus.DONE);
                        successMessage("mark-done");
                    } else failMessage("Invalid mark-done arguments");
                    break;

                case "mark-todo":
                    if (args.length == 2) {
                        t.updateStatus(Integer.parseInt(args[1]), TaskStatus.TODO);
                        successMessage("mark-todo");
                    } else failMessage("Invalid mark-todo arguments");
                    break;

                case "list":
                    List<Task> task;
                    if (args.length > 2) {
                        failMessage("Invalid list arguments");
                        return;
                    } else if (args.length == 2) {
                        String s = args[1].toUpperCase().replace('-', '_');
                        if (!(s.equals("DONE") || s.equals("IN_PROGRESS") || s.equals("TODO"))) {
                            failMessage("Invalid status");
                            return;
                        }
                        task = t.findByStatus(TaskStatus.valueOf(s));
                    } else {
                        task = t.findAll();
                    }
                    for (Task x : task) System.out.println(x);
                    break;


                case "delete":
                    if (args.length == 2) {
                        t.delete(Integer.parseInt(args[1]));
                        successMessage("delete");
                    } else failMessage("Invalid delete arguments");
                    break;
                default:
                    failMessage("Invalid command");

            }
        } catch (NumberFormatException e) {
            failMessage("Invalid ID format");
        } catch (TaskNotFoundException e) {
            System.out.println(e.getMessage());
        }catch (IOException e){
         failMessage("IOException");
        }
    }


        }


