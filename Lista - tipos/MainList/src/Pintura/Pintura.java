package Pintura;

import java.util.List;

//MeuTipo é uma um método Genérico
//Atribuimos ao lado do nome da classe deixando entre < .... >
public class Pintura <MeuTipo> {

    //Criamos uma lista privado do método generico que vai receber 'pinturas'
    private List<MeuTipo> pinturas;
    private String tipo;
    private String marca;
    private int preco;

    //Método construtor com a lista 'MeuTipo' atribuida
    public Pintura(List<MeuTipo> pinturas, String tipo, String marca, int preco) {
        this.pinturas = pinturas;
        this.tipo = tipo;
        this.marca = marca;
        this.preco = preco;
    }


    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }

    public void pintar(MeuTipo coisa){
        this.pinturas.add(coisa);

    }
}
