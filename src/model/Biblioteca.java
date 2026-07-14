package model;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<ItemBiblioteca> itens;

    public Biblioteca() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemBiblioteca item) {
        this.itens.add(item);
    }

    public void listarItens() {
        for (ItemBiblioteca item : itens) {
            item.exibirDetalhes();
        }
    }

    public ItemBiblioteca buscarItemPorTitulo(String titulo) {
        for (ItemBiblioteca item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }
        return null;
    }

    public boolean removerItem(String titulo) {
        return itens.removeIf(item -> item.getTitulo().equalsIgnoreCase(titulo));
    }
}
