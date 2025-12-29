package com.subject.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.subject.management.model.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {
}
