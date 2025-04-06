package com.pbl.sehrersterprototyp.repositories;

import com.pbl.sehrersterprototyp.models.StudentObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentObject,Long> {

    Optional<StudentObject> findById(long id);

    Optional<StudentObject> findByRollNo(String rollNo);

    Optional<StudentObject> findByEmail(String email);

}
