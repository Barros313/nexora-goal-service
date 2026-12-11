package org.barros.nexoragoalservice.model;

import java.util.Objects;

public class ProgressPercentage {

    private Double value;

    public ProgressPercentage(Double value) {
        this.value = validate(value);
    }

    private static Double validate(Double value) {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Invalid percentage value");
        }

        return value;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProgressPercentage that = (ProgressPercentage) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return "ProgressPercentage{" +
                "value=" + value +
                '}';
    }
}
