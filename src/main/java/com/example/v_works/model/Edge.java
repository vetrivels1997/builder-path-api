package com.example.v_works.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "edge")
public class Edge {

    @Id
    private String id;

    private String sourceNodeId;
    private String targetNodeId;

    @Embedded
    private Condition condition;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSourceNodeId() {
        return sourceNodeId;
    }

    public void setSourceNodeId(String sourceNodeId) {
        this.sourceNodeId = sourceNodeId;
    }

    public String getTargetNodeId() {
        return targetNodeId;
    }

    public void setTargetNodeId(String targetNodeId) {
        this.targetNodeId = targetNodeId;
    }

    public Condition getCondition() {
        return condition;
    }

    public void setCondition(Condition condition) {
        this.condition = condition;
    }
}
