package com.example.schoolmanagementsoftware.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {

    @Id
    private Integer id;

    @NotEmpty(message = "Area cannot be empty")
    @Size(min = 2, max = 80, message = "Area must be 2 to 80 characters")
    @Column(columnDefinition = "varchar(80) not null")
    private String area;

    @NotEmpty(message = "Street cannot be empty")
    @Size(min = 2, max = 120, message = "Street must be 2 to 120 characters")
    @Column(columnDefinition = "varchar(120) not null")
    private String street;

    @NotNull(message = "Building number is required")
    @Positive(message = "Building number must be greater than 0")
    @Column(columnDefinition = "int not null")
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher;

}
