package com.bbva.qwia.lib.r002.impl.bean;

public class IdentificationDocument {

    private String code;
    private String description;

    public IdentificationDocument(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
