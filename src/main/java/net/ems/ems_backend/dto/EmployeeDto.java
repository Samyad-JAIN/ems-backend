package net.ems.ems_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//DTO (Data transfer object) employeedto transfers the data between client and server)

public class EmployeeDto
{
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
