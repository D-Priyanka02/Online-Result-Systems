package com.resultmanagement.repository;

import com.resultmanagement.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByRollNo(String rollNo);
}
