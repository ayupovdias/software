package kz.bitlab.taskmanagement.dto.shortDto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CommentShortDTO {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
    private String username;
}
