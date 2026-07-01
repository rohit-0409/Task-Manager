package org.taskmanager.taskmanager.controller;

import org.springframework.web.bind.annotation.*;

import org.taskmanager.taskmanager.model.Task;
import org.taskmanager.taskmanager.service.TaskService;

import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getTasks(){
        return taskService.getTasks();
    }

    @PostMapping
    public Task postTask(@RequestBody Task task) {
        return taskService.postTask(task);
    }

    @GetMapping("/{id}")
    public Task getTasgById(@PathVariable int id){
        Task task = taskService.getTaskById(id);
        System.out.println(
                "Id: "+task.getId()+
                        "Title: "+task.getTitle()+
                        "Completed: "+task.isCompleted()
        );
        return task;
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id){
        return taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable int id,@RequestBody Task task){
        return taskService.updateTask(id,task);
    }
}
