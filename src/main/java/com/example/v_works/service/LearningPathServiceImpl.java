package com.example.v_works.service;


import com.example.v_works.model.LearningPath;
import com.example.v_works.repo.LearningPathRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LearningPathServiceImpl implements LearningPathService {

    @Autowired
    private   LearningPathRepository repository;



    @Override
    public LearningPath save(LearningPath entity) {
        return repository.save(entity);
    }

    @Override
    public LearningPath  getById(String id) {

        return repository.findById(id).get();
    }


}
