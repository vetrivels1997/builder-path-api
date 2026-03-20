package com.example.v_works.service;

import com.example.v_works.model.LearningPath;
import org.springframework.stereotype.Service;

@Service
public interface LearningPathService {

    public LearningPath save(LearningPath entity);
    public LearningPath  getById(String id);
}
