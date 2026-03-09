package com.project.fitnessTracker.repository;

import com.project.fitnessTracker.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRespository extends JpaRepository<Activity,String> {
    List<Activity> findByUserId(String userId);
}
