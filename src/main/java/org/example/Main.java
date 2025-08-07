package org.example;

import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.dao.AluguelDAO;
import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;
import org.example.models.Cliente;
import org.example.models.Filme;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import static org.example.dao.AluguelDAO.listarAlugueisDevolucoes;

public class Main {
    static Scanner SC = new Scanner(System.in);
    static boolean sair = false;

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        while (!sair) {
            System.out.println("\n========= MENU ========");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Cadastrar novo Filme");
            System.out.println("3 - Realizar Aluguel");
            System.out.println("4 - Devolver Filme");
            System.out.println("5 - Listar todos os Clientes");
            System.out.println("7 - Listar todos os Filmes");
            System.out.println("8 - Listar todos os Aluguéis");
            System.out.println("9 - Listar aluguéis pendentes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = SC.nextInt();
            SC.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    cadastrarFilme();
                    break;
                case 3:
                    alugarFilme();
                    break;
                case 4:
                    devolverFilmes();
                    break;
                case 5:
                    listarClientes();
                    break;
                case 7:
                    listarFilmes();
                    break;
                case 8:
                    listarAlugueis();
                    break;
                case 9:
                    listarAlugueisPendentes();
                    break;
                case 0:
                    sair = true;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }

    public static void cadastrarCliente() {
        System.out.print("Digite o nome do cliente: ");
        String nome = SC.nextLine();

        System.out.print("Digite o email do cliente: ");
        String email = SC.nextLine();

        Cliente cliente = new Cliente(nome, email);
        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliente(cliente);

        System.out.println("Cliente cadastrado com sucesso!");
    }

    public static void cadastrarFilme() {
        System.out.print("Digite o título do filme: ");
        String titulo = SC.nextLine();

        System.out.print("Digite o gênero do filme: ");
        String genero = SC.nextLine();

        int anoLancamento = 0;
        boolean anoValido = false;
        while (!anoValido) {
            System.out.print("Digite o ano de lançamento do filme: ");
            String entrada = SC.nextLine();
            try {
                anoLancamento = Integer.parseInt(entrada);
                anoValido = true;
            } catch (NumberFormatException e) {
                System.out.println("Ano inválido. Por favor, digite um número válido.");
            }
        }

        Filme filme = new Filme(titulo, genero, anoLancamento);
        FilmeDAO dao = new FilmeDAO();
        dao.cadastrarFilme(filme);

        System.out.println("Filme cadastrado com sucesso!");
    }


    public static void alugarFilme() {
        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> clientes = clienteDAO.listarClientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado para realizar aluguel.");
            return;
        }

        System.out.println("Clientes disponíveis:");
        for (Cliente c : clientes) {
            System.out.println("id:" + c.getId() + " nome: " + c.getNome());
        }

        System.out.print("Digite o ID do cliente que irá alugar: ");
        int clienteId = SC.nextInt();
        SC.nextLine();

        FilmeDAO filmeDAO = new FilmeDAO();
        List<Filme> filmes = filmeDAO.listarFilmes();

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado para aluguel.");
            return;
        }

        System.out.println("Filmes disponíveis:");
        for (Filme f : filmes) {
            System.out.println(f.getId() + " - " + f.getTitulo());
        }

        System.out.print("Digite o ID do filme que será alugado : ");
        int filmeId = SC.nextInt();
        SC.nextLine();

        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(clienteId, filmeId, data, null);
        AluguelDAO aluguelDAO = new AluguelDAO();
        aluguelDAO.cadastrarAluguel(aluguel);

        System.out.println("Aluguel realizado com sucesso!");
    }

    public static void devolverFilmes() {
        List<AluguelDevolucao> pendentes = listarAlugueisDevolucoes();

        if (pendentes.isEmpty()) {
            System.out.println("Não há aluguéis pendentes para devolução.");
            return;
        }

        System.out.println("Aluguéis pendentes:");
        for (AluguelDevolucao a : pendentes) {
            System.out.println("ID Aluguel: " + a.getId() +
                    ", Filme: " + a.getTituloFilme() +
                    ", Cliente: " + a.getClienteNome() +
                    ", Data do aluguel: " + a.getAluguel());
        }

        System.out.print("Digite o ID do aluguel para devolver: ");
        int aluguelId = SC.nextInt();
        SC.nextLine();

        AluguelDAO aluguelDAO = new AluguelDAO();

    }

    public static void listarClientes() {
        ClienteDAO dao = new ClienteDAO();
        List<Cliente> clientes = dao.listarClientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("Lista de Clientes:");
        for (Cliente c : clientes) {
            System.out.println("ID: " + c.getId() + " - Nome: " + c.getNome() + " - Email: " + c.getEmail());
        }
    }

    public static List<Filme> listarFilmes() {
        FilmeDAO dao = new FilmeDAO();
        List<Filme> filmes = dao.listarFilmes();

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return filmes;
        }

        System.out.println("Lista de Filmes:");
        for (Filme f : filmes) {
            System.out.println("ID: " + f.getId() + " - Título: " + f.getTitulo() +
                    " - Gênero: " + f.getGenero() +
                    " - Ano: " + f.getAnoLancamento());
        }
        return filmes;
    }


    public static void listarAlugueis() {
        List<AluguelDevolucao> alugueis = listarAlugueisDevolucoes();

        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel registrado.");
            return;
        }

        System.out.println("Aluguéis:");
        for (AluguelDevolucao a : alugueis) {
            System.out.println("ID: " + a.getId() +
                    ", Filme: " + a.getTituloFilme() +
                    ", Cliente: " + a.getClienteNome() +
                    ", Data do aluguel: " + a.getAluguel() +
                    ", Data devolução: " + (a.getDataDevolucao() != null ? a.getDataDevolucao() : "Pendente"));
        }
    }

    public static void listarAlugueisPendentes() {
        List<AluguelDevolucao> alugueis = listarAlugueisDevolucoes();

        boolean temPendentes = false;
        System.out.println("Aluguéis Pendentes:");
        for (AluguelDevolucao a : alugueis) {
            if (a.getDataDevolucao() == null) {
                System.out.println("ID: " + a.getId() +
                        ", Filme: " + a.getTituloFilme() +
                        ", Cliente: " + a.getClienteNome() +
                        ", Data do aluguel: " + a.getAluguel());
                temPendentes = true;
            }
        }
        if (!temPendentes) {
            System.out.println("Nenhum aluguel pendente.");
        }
    }
}
