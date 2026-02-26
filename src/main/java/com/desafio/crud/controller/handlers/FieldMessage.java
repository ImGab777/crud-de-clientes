package com.desafio.crud.controller.handlers;


public class FieldMessage {
    private String fieldName;
    private String message;

    public FieldMessage(String fieldName, String message) {
        this.fieldName = fieldName;
        this.message = message;
    }

    // Gerar Getters
    public String getFieldName() { return fieldName; }
    public String getMessage() { return message; }
}