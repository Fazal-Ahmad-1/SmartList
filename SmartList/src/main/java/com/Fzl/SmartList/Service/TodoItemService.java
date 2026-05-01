package com.Fzl.SmartList.Service;

import com.Fzl.SmartList.Entity.TodoItem;
import com.Fzl.SmartList.Entity.TodoItemDTO;
import com.Fzl.SmartList.Entity.User;
import com.Fzl.SmartList.Repository.TodoItemRepository;
import com.Fzl.SmartList.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoItemService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TodoItemRepository itemRepository;

    public ResponseEntity<?> addItem(TodoItemDTO itemDTO, int userId){

        User user = userRepository.findById(userId).orElse(null);

        if(user == null){
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }

        TodoItem item = new TodoItem();
        item.setTitle(itemDTO.getTitle());
        item.setDescription(itemDTO.getDescription());
        item.setUser(user);

        return new ResponseEntity<>(itemRepository.save(item), HttpStatus.CREATED);
    }

    public ResponseEntity<?> deleteItem(int id){
        TodoItem item=itemRepository.findById(id).orElse(null);
        if(item==null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        itemRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    public ResponseEntity<?> getAllItems(int userId){
        List<TodoItem>itemList=itemRepository.findByUserId(userId);
        return new ResponseEntity<>(itemList,HttpStatus.OK);
    }

}
