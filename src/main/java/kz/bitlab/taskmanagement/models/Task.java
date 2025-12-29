package kz.bitlab.taskmanagement.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task extends BaseEntity {

    @Column(name="title", nullable=false)
    private String title;

    @Column(name="description", columnDefinition="TEXT")
    private String description;

    @Column(name="status")
    private Integer status=0;

    @Column(name="deadline")
    private LocalDate deadline;

    @Column(name="created_by")
    private Long createdBy;

    @Column(name="assigned_to")
    private Long assignedTo;

    @Column(name="created_at")
    private LocalDateTime createdAt=LocalDateTime.now();

    @Column(name="updated_at")
    private LocalDateTime updatedAt=LocalDateTime.now();
}
