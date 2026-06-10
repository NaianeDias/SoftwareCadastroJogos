package batatinhafrita123;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Participante> participantes = new ArrayList<>();
    static List<Local> locais = new ArrayList<>();
    private static List<Desafio> desafios = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- MENU ROUND 6 ---");
            System.out.println("1 - Cadastrar Participante");
            System.out.println("2 - Cadastrar Local");
            System.out.println("3 - Cadastrar Desafio");
            System.out.println("4 - Editar Participante");
            System.out.println("5 - Editar Desafio");
            System.out.println("6 - Excluir Participante");
            System.out.println("7 - Excluir Desafio");
            System.out.println("8 - Visualizar Participantes");
            System.out.println("9 - Visualizar Locais");
            System.out.println("10 - Visualizar Desafios");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrarParticipante(sc);
                case 2 -> cadastrarLocal(sc);
                case 3 -> cadastrarDesafio(sc);
                case 4 -> editarParticipante(sc);
                case 5 -> editarDesafio(sc);
                case 6 -> excluirParticipante(sc);
                case 7 -> excluirDesafio(sc);
                case 8 -> visualizarParticipantes();
                case 9 -> visualizarLocais();
                case 10 -> visualizarDesafios();
                case 0 -> System.out.println("Encerrando o programa...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarParticipante(Scanner sc) {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Número: ");
        String numero = sc.nextLine();
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        sc.nextLine();

        if (idade < 18) {
            System.out.println("Participante deve ter 18 anos ou mais.");
            return;
        }
        participantes.add(new Participante(nome, numero, idade));
        System.out.println("Participante cadastrado.");
    }

    private static void editarParticipante(Scanner sc) {
        System.out.print("Número do participante para editar: ");
        String numero = sc.nextLine();
        for (Participante p : participantes) {
            if (p.getNumero().equals(numero)) {
                System.out.print("Novo nome: ");
                p.setNome(sc.nextLine());
                System.out.print("Nova idade: ");
                int idade = sc.nextInt();
                sc.nextLine();
                if (idade >= 18) p.setIdade(idade);
                System.out.print("Novo número: ");
                p.setNumero(sc.nextLine());
                System.out.println("Participante editado.");
                return;
            }
        }
        System.out.println("Participante não encontrado.");
    }

    private static void excluirParticipante(Scanner sc) {
        System.out.print("Número do participante para excluir: ");
        String numero = sc.nextLine();
        participantes.removeIf(p -> p.getNumero().equals(numero));
        System.out.println("Participante excluído.");
    }

    private static void visualizarParticipantes() {
        if (participantes.isEmpty()) System.out.println("Nenhum cadastrado.");
        else participantes.forEach(System.out::println);
    }

    private static void cadastrarLocal(Scanner sc) {
        System.out.print("Nome do local: ");
        String nome = sc.nextLine();
        System.out.print("Capacidade máxima: ");
        int capacidade = sc.nextInt();
        sc.nextLine();
        locais.add(new Local(nome, capacidade));
        System.out.println("Local cadastrado.");
    }

    private static void visualizarLocais() {
        if (locais.isEmpty()) System.out.println("Nenhum cadastrado.");
        else locais.forEach(System.out::println);
    }

    private static void cadastrarDesafio(Scanner sc) {
        if (desafios.size() >= 5) { System.out.println("Limite atingido."); return; }
        System.out.print("Nome do desafio: ");
        String nome = sc.nextLine();
        System.out.print("Mínimo participantes: ");
        int minimo = sc.nextInt();
        System.out.print("Classificados: ");
        int classificados = sc.nextInt();
        sc.nextLine();

        System.out.print("Qtd regras: ");
        int qtd = sc.nextInt(); sc.nextLine();
        List<String> regras = new ArrayList<>();
        for (int i = 0; i < qtd; i++) {
            System.out.print("Regra " + (i + 1) + ": ");
            regras.add(sc.nextLine());
        }

        if (locais.isEmpty()) { System.out.println("Nenhum local disponível."); return; }
        for (int i = 0; i < locais.size(); i++) System.out.println((i + 1) + " - " + locais.get(i));
        System.out.print("Escolha o local: ");
        int escolha = sc.nextInt(); sc.nextLine();

        Local localEscolhido = locais.get(escolha - 1);
        desafios.add(new Desafio(nome, minimo, classificados, regras, localEscolhido));
        System.out.println("Desafio cadastrado.");
    }

    private static void editarDesafio(Scanner sc) {
        System.out.print("Nome do desafio para editar: ");
        String nome = sc.nextLine();
        for (Desafio d : desafios) {
            if (d.getNome().equalsIgnoreCase(nome)) {
                System.out.print("Novo nome: ");
                d.setNome(sc.nextLine());
                System.out.print("Novo mínimo: ");
                d.setMinimoParticipantes(sc.nextInt());
                System.out.print("Novos classificados: ");
                d.setClassificados(sc.nextInt());
                sc.nextLine();
                System.out.println("Desafio editado.");
                return;
            }
        }
        System.out.println("Não encontrado.");
    }

    private static void excluirDesafio(Scanner sc) {
        System.out.print("Nome do desafio para excluir: ");
        String nome = sc.nextLine();
        desafios.removeIf(d -> d.getNome().equalsIgnoreCase(nome));
        System.out.println("Excluído.");
    }

    private static void visualizarDesafios() {
        if (desafios.isEmpty()) System.out.println("Nenhum cadastrado.");
        else desafios.forEach(System.out::println);
    }
}