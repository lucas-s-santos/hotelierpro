package com.example.hospede.model;

public enum TipoQuarto {
    SOLTEIRO("Solteiro"),
    CASAL("Casal"),
    SUITE("Suíte"),
    DELUXE("Deluxe");

    private final String displayValue;

    TipoQuarto(String displayValue) {
        this.displayValue = displayValue;
    }

    public String getDisplayValue() {
        return displayValue;
    }
}
