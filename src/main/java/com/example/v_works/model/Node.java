package com.example.v_works.model;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "node")
public class Node {

    @Id
    private String id;

    private String componentId;
    private double x;
    private double y;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getComponentId() {
        return componentId;
    }

    public void setComponentId(String componentId) {
        this.componentId = componentId;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
