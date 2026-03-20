package com.example.v_works.model;

import com.example.v_works.dto.Canvas;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;


@Entity
@Table(name = "learning_paths")
public class LearningPath {

    @Id
    private String id;  // matches your payload ID type

    private String name;
    private String description;
    private String status;
    private int version;

    @Embedded
    private Canvas canvas;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Node> nodes;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Edge> edges;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    public List<Node> getNodes() {
        return nodes;
    }

    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public void setEdges(List<Edge> edges) {
        this.edges = edges;
    }
}
