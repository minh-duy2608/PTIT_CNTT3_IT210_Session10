package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.entity.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    
    private List<TaskItem> taskList = new ArrayList<>();
    
    public TaskController() {
        initializeMockData();
    }
    
    private void initializeMockData() {
        taskList.add(new TaskItem("TASK001", "Hoan thanh bao cao tai chinh", LocalDate.now().plusDays(7), "HIGH"));
        taskList.add(new TaskItem("TASK002", "Chuan bi cho cuoc hop", LocalDate.now().plusDays(3), "MEDIUM"));
        taskList.add(new TaskItem("TASK003", "Sua loi code trang web", LocalDate.now().plusDays(5), "LOW"));
    }
    
    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }
    
    @GetMapping("/form")
    public String showTaskForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }
    
    @PostMapping
    public String addTask(@Valid TaskItem taskItem, BindingResult bindingResult, 
                         Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "task-form";
        }
        
        taskItem.setId("TASK" + String.format("%03d", taskList.size() + 1));
        taskList.add(taskItem);
        
        redirectAttributes.addFlashAttribute("successMessage", "Them cong viec thanh cong");
        
        return "redirect:/tasks";
    }
}
