package br.com.FelipeBarboz.todolist.service;

import br.com.FelipeBarboz.todolist.model.ToDoList;
import br.com.FelipeBarboz.todolist.repository.ToDoListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ToDoListService {
    private ToDoListRepository toDoListRepository;

    public ToDoListService(ToDoListRepository toDoListRepository) {
        this.toDoListRepository = toDoListRepository;
    }

    public List<ToDoList> findAllToDoLists(){
        return toDoListRepository.findAll();
    }

    public ToDoList findToDoListById(UUID id){
        return findToDoListOrThrow(id);
    }

    public ToDoList createToDoList(String title){
        ToDoList newToDoList = new ToDoList(
                UUID.randomUUID(),
                title,
                LocalDateTime.now()
        );

        return toDoListRepository.save(newToDoList);
    }

    @Transactional
    public ToDoList updateToDoListTitle(UUID id, String title){
        ToDoList toDoList = findToDoListOrThrow(id);
        toDoList.changeTitle(title);

        return toDoList;
    }

    public void deleteToDoList(UUID id){
        ToDoList toDoList = findToDoListOrThrow(id);
        toDoListRepository.delete(toDoList);
    }

    private ToDoList findToDoListOrThrow(UUID id){
        if (id == null){
            throw new RuntimeException("Id can't be null");
        }

        return toDoListRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("To do list not found"));
    }
}
