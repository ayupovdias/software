package kz.bitlab.taskmanagement.dto.shortDto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class TaskShortDTO {
    private Long id;
    private String title;
    private Integer status;
    private LocalDate deadline;
    private Long assignedTo;
    private LocalDateTime createdAt;
}
