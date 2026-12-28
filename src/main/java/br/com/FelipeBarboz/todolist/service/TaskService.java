package br.com.FelipeBarboz.todolist.service;

import br.com.FelipeBarboz.todolist.model.Task;
import br.com.FelipeBarboz.todolist.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TaskService {
    private TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAllTasks(){
        return taskRepository.findAll();
    }

    public Task findTaskById(UUID id){
        return findTaskOrThrow(id);
    }

    public Task createTask(String title, String description, boolean isDone){
        Task newtask = new Task(
                UUID.randomUUID(),
                title,
                description,
                isDone,
                LocalDateTime.now()
        );

        return taskRepository.save(newtask);
    }

    @Transactional
    public Task updateTaskTitle(UUID id, String title){
        Task task = findTaskOrThrow(id);
        task.changeTitle(title);

        return task;
    }

    @Transactional
    public Task updateTaskDescription(UUID id, String description){
        Task task = findTaskOrThrow(id);
        task.changeDescription(description);

        return task;
    }

    @Transactional
    public Task updateTaskState(UUID id){
        Task task = findTaskOrThrow(id);
        task.toggleState();

        return task;
    }

    public void deleteTask(UUID id){
        Task task = findTaskOrThrow(id);
        taskRepository.delete(task);
    }

    private Task findTaskOrThrow(UUID id){
        if (id == null){
            throw new RuntimeException("Id can't be null");
        }

        return taskRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Task not found"));
    }
}
