package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.DadosLivro;
import com.alura.literalura.model.DadosResposta;
import com.alura.literalura.model.Livro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import com.alura.literalura.service.ConsumoApi;
import com.alura.literalura.service.ConverteDados;

import java.util.Optional;
import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://gutendex.com/books/?search=";


    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }
    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    
                    ----------------------------------------
                    📚 Bem-vindo ao LiterAlura! 📚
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
            System.out.println("Digite a opção desejada: ");
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    buscarLivroNaWeb();
                    break;
                case 2:
                    System.out.println("Opção 2 - Em breve listaremos os livros do banco...");
                    break;
                case 3:
                    System.out.println("Opção 3 - Em breve listaremos os autores...");
                    break;
                case 4:
                    System.out.println("Opção 4 - Em breve buscaremos por ano...");
                    break;
                case 5:
                    System.out.println("Opção 5 - Em breve filtraremos por idioma...");
                    break;
                case 0:
                    System.out.println("Encerrando o LiterAlura. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

            if (opcao != 0) {
                System.out.println("\nPressione ENTER para continuar ou digite 'n' para sair...");
                var continuar = leitura.nextLine();

                if (continuar.equalsIgnoreCase("n")) {
                    opcao = 0;
                    System.out.println("Encerrando o LiterAlura. Até logo!");
                }
            }
        }
    }

    private void buscarLivroNaWeb() {
        System.out.println("Digite o nome do livro para busca:");
        var nomeLivro = leitura.nextLine();
        var json = consumoApi.obterDados(ENDERECO + nomeLivro.replace(" ", "%20"));
        DadosResposta dados = conversor.obterDados(json, DadosResposta.class);

        if (dados.resultados() != null && !dados.resultados().isEmpty()) {
            DadosLivro dadosLivro = dados.resultados().get(0);


            Livro livro = new Livro(dadosLivro);
            Autor autor = new Autor(dadosLivro.autores().get(0));


            Optional<Autor> autorExistente = autorRepository.findByNome(autor.getNome());
            if (autorExistente.isPresent()) {
                autor = autorExistente.get();
            } else {
                autorRepository.save(autor); // Salva o autor novo
            }


            livro.setAutor(autor);

            try {
                livroRepository.save(livro);
                System.out.println("\nLivro Encontrado e Salvo no Banco de Dados:");
                System.out.println(livro);
            } catch (Exception e) {
                System.out.println("\nEste livro já está cadastrado no banco de dados!");
            }

        } else {
            System.out.println("\nLivro não encontrado na API.");
        }
    }
}