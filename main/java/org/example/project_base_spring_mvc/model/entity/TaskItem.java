package org.example.project_base_spring_mvc.model.entity;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class TaskItem {
    private String id;

    @NotBlank(message = "Tên công viêc không duoc de trong")
    @Size(min = 5, message = "Tên công viêc phai co it nhat 5 ky tu")
    private String title;

    @NotNull(message = "Ngay hoan thanh la ngay bat buoc")
    @Future(message = "Ngay hoan thanh phai la ngay trong tuong lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;

    @NotBlank(message = "Muc do uu tien la bat buoc")
    @Pattern(regexp = "^(HIGH|MEDIUM|LOW)$", message = "Muc do uu tien chi duoc phep là HIGH, MEDIUM, or LOW")
    private String priority;
    public TaskItem() {
    }

    public TaskItem(String id, String title, LocalDate deadline, String priority) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
