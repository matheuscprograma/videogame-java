package com.sgp.app.modelo;

public class VideoGame {
    public String fabricante;
    private String modelo;
    public String cor;
    private int anoProducao;
    private int quantidadeJogos;

    public VideoGame(String fabricante, String modelo, String cor, int anoProducao, int quantidadeJogos) {
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.cor = cor;
        this.anoProducao = anoProducao;
        this.quantidadeJogos = quantidadeJogos;
    }

    public void ligar() {
        System.out.println("Plim");
    }

    public String getFabricante(){
        return fabricante;
    }

    public String getModelo(){
        return modelo;
    }

    public String getCor(){
        return cor;
    }

    public int getAnoproducao(){
        return anoProducao;
    }

    public int getQuantidadeJogos(){
        return quantidadeJogos;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setAnoproducao(int anoProducao) {
        this.anoProducao = anoProducao;
    }

    public void setQuantidadeJogos(int quantidadeJogos) {
        this.quantidadeJogos = quantidadeJogos;
    }


    @Override
    public String toString() {
        return "Video Game [fabricante=" + fabricante + ", modelo=" + modelo + ", cor=" + cor + ", ano de producao=" + anoProducao + ", quantidade de jogos=" + quantidadeJogos +"]";
    }
}


