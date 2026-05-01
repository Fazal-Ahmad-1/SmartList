package com.Fzl.SmartList.Repository;

import com.Fzl.SmartList.Entity.TodoItem;
import com.Fzl.SmartList.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoItemRepository extends JpaRepository<TodoItem,Integer> {
    TodoItem findByTitle(String title);
    List<TodoItem> findByUserId(int userId);

}
