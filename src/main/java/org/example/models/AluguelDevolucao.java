package org.example.models;

import org.example.dao.Conexao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDevolucao extends Aluguel {

    private String tituloFilme;
    private String clienteNome;

    public AluguelDevolucao(int idAluguel, LocalDate dataAluguel, String tituloFilme, String clienteNome) {
        super(idAluguel, dataAluguel);
        this.tituloFilme = tituloFilme;
        this.clienteNome = clienteNome;
    }




        public String getTituloFilme () {
            return tituloFilme;
        }

        public void setTituloFilme (String tituloFilme){
            this.tituloFilme = tituloFilme;
        }

        public String getClienteNome () {
            return clienteNome;
        }

        public void setClienteNome (String clienteNome){
            this.clienteNome = clienteNome;
        }
    }
