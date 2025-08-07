package org.example.models;

import java.time.LocalDate;
import java.util.Date;

public class Aluguel {

    private int id;
    private int clienteId;
    private int filmeId;
    private LocalDate aluguel;
    private LocalDate dataAluguel;
    private Date dataDevolucao;

    public Aluguel (int id, int clienteId, int filmeId, LocalDate dataAluguel, Date dataDevolucao){
        this.id = id;
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.aluguel = aluguel;
        this.dataAluguel = dataAluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel (int clienteId, int filmeId, LocalDate dataAluguel, Date dataDevolucao){
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.aluguel = aluguel;
        this.dataAluguel = dataAluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel (int id, LocalDate aluguel){
        this.id = id;
        this.aluguel = aluguel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getFilmeId() {
        return filmeId;
    }

    public void setFilmeId(int filmeId) {
        this.filmeId = filmeId;
    }

    public LocalDate getAluguel() {
        return aluguel;
    }

    public void setAluguel(LocalDate aluguel) {
        this.aluguel = aluguel;
    }

    public LocalDate getDataAluguel() {
        return dataAluguel;
    }

    public void setDataAluguel(LocalDate dataAluguel) {
        this.dataAluguel = dataAluguel;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }


}
