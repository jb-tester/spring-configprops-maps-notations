package com.mytests.spring.springconfigpropsmapsnotations;


public enum MyEnum {
    CPP("C++"),
    ERROR_1("ERROR-1"),
    OK("OK!"),
    SLASH("MORE/LESS");

    private final String literal;

    MyEnum(String literal) {
        this.literal = literal;
    }

    public String getLiteral() {
        return literal;
    }
}
