package kz.bitlab.taskmanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileDTO {
    private Long id;
    private String name;
    private String surname;
    private String address;
    private Integer age;
}
