package com.example.v_works.control;

import com.example.v_works.dto.AvailableContentResponse;
import com.example.v_works.model.LearningPath;
import com.example.v_works.service.ComponentService;
import com.example.v_works.service.LearningPathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class LearningPathController {

    @Autowired
    private final LearningPathService service;
    @Autowired
    private ComponentService componentService;

    public LearningPathController(LearningPathService service) {
        this.service = service;
    }

    @PostMapping("/learning-paths")
    public ResponseEntity<LearningPath> save(@RequestBody LearningPath entity) {
        return ResponseEntity.ok(service.save(entity));
    }

    @GetMapping("/learning-paths/{id}")
    public ResponseEntity<LearningPath> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/components")
    public AvailableContentResponse getComponents() {
        return componentService.getComponents();
    }
}
