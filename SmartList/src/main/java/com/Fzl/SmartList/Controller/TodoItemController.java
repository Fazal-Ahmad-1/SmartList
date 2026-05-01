package com.Fzl.SmartList.Controller;

import com.Fzl.SmartList.Entity.TodoItemDTO;
import com.Fzl.SmartList.Repository.TodoItemRepository;
import com.Fzl.SmartList.Service.TodoItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/items")
public class TodoItemController {
    @Autowired
    private TodoItemService itemService;
    @Autowired
    private TodoItemRepository todoItemRepository;

    @PostMapping("/addItem/{id}")
    public ResponseEntity<?> addItem(@RequestBody TodoItemDTO itemDTO, @PathVariable int id){
        return itemService.addItem(itemDTO,id);
    }

    @DeleteMapping("/deleteItem/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable int id){
        return itemService.deleteItem(id);
    }

    @GetMapping("/getAll/{id}")
    public ResponseEntity<?> getAllItems(@PathVariable int id){
        return itemService.getAllItems(id);
    }
}
