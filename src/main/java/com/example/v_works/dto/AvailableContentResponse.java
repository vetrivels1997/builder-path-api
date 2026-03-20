package com.example.v_works.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class AvailableContentResponse {

    @JsonProperty("items")
    private List<Component> items;

    @JsonProperty("totalCount")
    private int totalCount;

    // Getters and setters
    public List<Component> getItems() {
        return items;
    }

    public void setItems(List<Component> items) {
        this.items = items;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }
}