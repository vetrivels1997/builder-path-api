package com.example.v_works.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;
import lombok.Data;


@Embeddable
public class Condition {

    private String type;      // assessment / unit
    private String metric;    // score, completion, etc.
    private String operator;  // eq, gte, between

    @Column(name = "condition_value")  // avoid reserved keyword
    private String value;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMetric() {
        return metric;
    }

    public void setMetric(String metric) {
        this.metric = metric;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
