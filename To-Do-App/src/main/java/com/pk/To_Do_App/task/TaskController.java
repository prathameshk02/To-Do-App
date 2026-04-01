package com.pk.To_Do_App.task;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    @Autowired
    private TaskRepo repo;

    @GetMapping
    public ResponseEntity<List<TaskItem>> getTask(){
        return new ResponseEntity<>(repo.findAll(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<TaskItem> addTask(@Valid @RequestBody TaskItem item){
        return new ResponseEntity<>(repo.save(item), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateTask(@PathVariable Long id){
        boolean exists = repo.existsById(id);
        if(exists){
            TaskItem taskItem = repo.findById(id).orElse(new TaskItem());
            boolean done = taskItem.isDone();
            taskItem.setDone(!done);
            repo.save(taskItem);
            return new ResponseEntity<>("updated",HttpStatus.OK);
        }
        return new ResponseEntity<>("not exist",HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id){
        boolean exist = repo.existsById(id);
        if(exist){
            repo.deleteById(id);
            return new ResponseEntity<>("deleted",HttpStatus.OK);
        }
        return new ResponseEntity<>("not exist",HttpStatus.NOT_FOUND);
    }
}
