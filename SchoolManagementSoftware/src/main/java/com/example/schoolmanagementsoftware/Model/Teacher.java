package com.example.schoolmanagementsoftware.Model;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
@Entity
public class Teacher {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

     @NotEmpty(message = "Name cannot be empty")
     @Size(min = 3, max = 60, message = "Name must be 3 to 60 characters")
     @Column(columnDefinition = "varchar(60) not null")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 21, message = "Age must be at least 21")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotNull(message = "Email is required")
    @Email(message = "Email is invalid")
    @Column(columnDefinition = "varchar(60) not null", unique = true)
    private String email;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than 0")
    @Column(columnDefinition = "int not null")
    private Integer salary;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "teacher")
    @PrimaryKeyJoinColumn
    private Address address;
}
