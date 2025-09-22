package com.plexus.holamundo;

public class HolamundoDto {
    public String getSaludo() {
        return saludo;
    }

    public void setSaludo(String saludo) {
        this.saludo = saludo;
    }

    public HolamundoDto(String saludo) {
        this.saludo = saludo;
    }

    private String saludo;
}
