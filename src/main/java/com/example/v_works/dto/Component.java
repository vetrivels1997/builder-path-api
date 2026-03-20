package com.example.v_works.dto;
import java.util.Map;

public class Component {

    private String id;
    private String title;
    private String shortDescription;
    private String type;
    private int approximateDurationMinutes;
    private Map<String, Map<String, Integer>> metadata;

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getApproximateDurationMinutes() { return approximateDurationMinutes; }
    public void setApproximateDurationMinutes(int approximateDurationMinutes) { this.approximateDurationMinutes = approximateDurationMinutes; }

    public Map<String, Map<String, Integer>> getMetadata() { return metadata; }
    public void setMetadata(Map<String, Map<String, Integer>> metadata) { this.metadata = metadata; }
}