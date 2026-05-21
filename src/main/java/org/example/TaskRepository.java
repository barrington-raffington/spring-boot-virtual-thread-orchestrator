package org.example;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // marks this interface as a data access mechanism for SpringBoot
public interface TaskRepository extends JpaRepository<TaskEntity, String> {
    //JpaRepository gives us access to .save(), .findAll(), .findById(), and .deleteById() out of the box.
}
