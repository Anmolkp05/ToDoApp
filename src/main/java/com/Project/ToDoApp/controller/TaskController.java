package com.Project.ToDoApp.controller;



import com.Project.ToDoApp.entity.ToDoEntity;
import com.Project.ToDoApp.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
@RequiredArgsConstructor
public class TaskController {


    private final TaskRepository taskRepository;

    @GetMapping({"/" ,"","/home"})
    public String showHomePage(Model model) {
        model.addAttribute("todos",taskRepository.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam String title){
        ToDoEntity newTodo = ToDoEntity.builder().title(title).Completed(false).build();
        taskRepository.save(newTodo);
        return "redirect:/";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id){
        ToDoEntity existingtodo = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("ToDo not Found: "+id));
        existingtodo.setCompleted(!existingtodo.getCompleted());
        taskRepository.save(existingtodo);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        ToDoEntity existingtodo = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("ToDo not Found: "+id));
        taskRepository.delete(existingtodo);
        return "redirect:/";
    }



}