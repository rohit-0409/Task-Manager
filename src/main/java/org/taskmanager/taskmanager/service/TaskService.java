package org.taskmanager.taskmanager.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.taskmanager.taskmanager.model.Task;
import org.taskmanager.taskmanager.repository.TaskRepository;

import java.util.List;
import java.util.ArrayList;


@Service
public class TaskService {

    private final TaskRepository taskRepository;
    TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public List<Task> getTasks(){
        return taskRepository.findAll();
    }

    public Task postTask(Task task){
        return taskRepository.save(task);
    }

    public Task getTaskById(int id){
       return taskRepository.findById(id).orElse(null);
    }

    public String deleteTask(int id){
        taskRepository.deleteById(id);
        return "REMOVED TASK ID: "+id;
    }

    public Task updateTask(int id, Task task) {
        task.setId(id);
        return taskRepository.save(task);
    }
}
