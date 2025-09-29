package org.example;

import java.util.Scanner;

public class Postagem {
    private String titulo;
    private String descricao;
    private int tipo; //0 - texto ; 1 - imagem ; 2 - vídeo

    public Postagem(String titulo, String descricao, int tipo) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public Postagem(){

    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) throws IllegalAccessException {
        if(tipo >= 0 && tipo < 4){
            this.tipo = tipo;
        }
        else{
            throw new IllegalAccessException("Tipo não permitido");
        }
    }

    public static void Implementando(){
        Postagem postagem = new Postagem("texto na praia", "Deus é fiel",0);
        Postagem imagem = new Postagem("Foto na praia", "Deus é fiel",1);
        Postagem video = new Postagem("Video na praia", "Deus é fiel",2);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o título da postagem: ");
        String titulo = scanner.nextLine();

        System.out.print("Digite a descrição da postagem: ");
        String descricao = scanner.nextLine();

        System.out.print("Digite o tipo da postagem: (0 - texto; 1 - imagem; 2 - video");
        int tipo = scanner.nextInt();

        Postagem postagem1 = new Postagem(titulo, descricao, tipo);

        scanner.close();

        MyBook myBook = new MyBook();
        myBook.compartilharPostagem(postagem1);

        Fotogram fotogram = new Fotogram();
        fotogram.compartilharImagem(postagem1);

        AnyTube anyTube = new AnyTube();
        anyTube.compartilharVideo(postagem1);
    }
}
