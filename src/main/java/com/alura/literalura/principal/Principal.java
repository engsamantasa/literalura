package com.alura.literalura.principal;

import com.alura.literalura.model.DadosLivro;
import com.alura.literalura.model.DadosResposta;
import com.alura.literalura.service.ConsumoApi;
import com.alura.literalura.service.ConverteDados;

import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);


    private ConsumoApi consumoApi = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();


    private final String ENDERECO = "https://gutendex.com/books/?search=";

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    
                    ----------------------------------------
                     📚
                    ----------------------------------------
                    Escolha o número de sua opção:
                    
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar nossos autores
                    4 - Listar autores em determinado ano
                    5 - Listar livros em determinado idioma
                    
                    0 - Sair
                    ----------------------------------------
                    """;

            System.out.println(menu);
            System.out.print("Digite a opção desejada: ");
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarLivroNaWeb();
                    break;
                case 0:
                    System.out.println("Encerrando o LiterAlura. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    private void buscarLivroNaWeb() {
        System.out.println("Digite o nome do livro para busca:");
        var nomeLivro = leitura.nextLine();


        var json = consumoApi.obterDados(ENDERECO + nomeLivro.replace(" ", "%20"));


        DadosResposta dados = conversor.obterDados(json, DadosResposta.class);


        if (dados.resultados() != null && !dados.resultados().isEmpty()) {
            DadosLivro livroEncontrado = dados.resultados().get(0);
            System.out.println("\nLivro Encontrado:");
            System.out.println(livroEncontrado);
        } else {
            System.out.println("\nLivro não encontrado na API.");
        }
    }
}