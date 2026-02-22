package com.Project.ToDoApp.repository;


// it is actually an interface
//repository is basically a clas or inferace that connects application to db aloowing us to save update retrieve data

import com.Project.ToDoApp.controller.TaskController;
import com.Project.ToDoApp.entity.ToDoEntity;
import org.springframework.data.jpa.repository.JpaRepository;



public interface TaskRepository extends JpaRepository<ToDoEntity,Long> {   //the name of the folder from where db is connected  and data type of id

}
