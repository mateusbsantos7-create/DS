package org.example.atvenum;

public enum Status {
    ABERTO("Aberto"),
    FECHADO("Fechado"),
    CONCLUIDO("Concluído");

    private String status;


    Status(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
