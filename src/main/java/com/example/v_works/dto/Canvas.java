package com.example.v_works.dto;
import jakarta.persistence.Embeddable;

@Embeddable
public class Canvas {
    private double zoom;
    private int offsetX;
    private int offsetY;

    // Constructors
    public Canvas() {}

    public Canvas(double zoom, int offsetX, int offsetY) {
        this.zoom = zoom;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    // Getters and Setters
    public double getZoom() { return zoom; }
    public void setZoom(double zoom) { this.zoom = zoom; }

    public int getOffsetX() { return offsetX; }
    public void setOffsetX(int offsetX) { this.offsetX = offsetX; }

    public int getOffsetY() { return offsetY; }
    public void setOffsetY(int offsetY) { this.offsetY = offsetY; }
}
