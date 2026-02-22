package com.Project.ToDoApp.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity  //sikhna hai ye sab
@Table(name = "tbl_todos")
@Data   //ye getter setter ko alag se ni likhne k lie hota hai isime sb aa jata hai lombok se
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ToDoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO )  //ye khd se id generate krega hmlog ko ni krna hga like 1 2 3...
    private Long id;

    @Column(nullable = false,unique = true)
    private String title;


    private Boolean Completed;
}
