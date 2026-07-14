package app;

import model.Biblioteca;
import model.Livro;
import model.Revista;
import model.ItemBiblioteca;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU BIBLIOTECA ---");
            System.out.println("1. Novo Livro");
            System.out.println("2. Nova Revista");
            System.out.println("3. Listar Itens");
            System.out.println("4. Buscar Item pelo Título");
            System.out.println("5. Excluir Item");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Título do Livro: ");
                    String tituloL = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    biblioteca.adicionarItem(new Livro(tituloL, autor));
                    System.out.println("Livro cadastrado com sucesso!");
                    break;
                case 2:
                    System.out.print("Título da Revista: ");
                    String tituloR = scanner.nextLine();
                    System.out.print("Número da Edição: ");
                    int edicao = scanner.nextInt();
                    biblioteca.adicionarItem(new Revista(tituloR, edicao));
                    System.out.println("Revista cadastrada com sucesso!");
                    break;
                case 3:
                    System.out.println("\n--- ITENS NA BIBLIOTECA ---");
                    biblioteca.listarItens();
                    break;
                case 4:
                    System.out.print("Digite o título para buscar: ");
                    String busca = scanner.nextLine();
                    ItemBiblioteca item = biblioteca.buscarItemPorTitulo(busca);
                    if (item != null) {
                        System.out.println("Item encontrado:");
                        item.exibirDetalhes();
                    } else {
                        System.out.println("Nenhum item encontrado com esse título.");
                    }
                    break;
                case 5:
                    System.out.print("Digite o título do item a ser excluído: ");
                    String tituloExcluir = scanner.nextLine();
                    if (biblioteca.removerItem(tituloExcluir)) {
                        System.out.println("Item removido com sucesso!");
                    } else {
                        System.out.println("Erro: Item não encontrado.");
                    }
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }
}
