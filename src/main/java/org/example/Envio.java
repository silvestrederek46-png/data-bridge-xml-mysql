package org.example;

public class Envio {
    private String codigo;
    private String origen;
    private String destino;

    public Envio(String codigo, String origen, String destino) {
        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
    }

    public String getCodigo() { return codigo; }
    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
}
