package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.DadosLivro;
import com.alura.literalura.model.DadosResposta;
import com.alura.literalura.model.Livro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import com.alura.literalura.service.ConsumoApi;
import com.alura.literalura.service.ConverteDados;

import java.util.List;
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
                    listarLivrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosNoAno();
                    break;
                case 5:
                    listarLivrosPorIdioma();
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

    private void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAll();

        if (livros.isEmpty()) {
            System.out.println("Nenhum livro registrado no banco de dados.");
        } else {
            System.out.println("\n--- Livros Registrados ---");
            livros.forEach(System.out::println);
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("Nenhum autor registrado no banco de dados.");
        } else {
            System.out.println("\n--- Autores Registrados ---");
            autores.forEach(a -> {
                System.out.println("Autor: " + a.getNome());
                System.out.println("Nascimento: " + a.getAnoNascimento());
                System.out.println("Falecimento: " + a.getAnoFalecimento());
                var titulos = a.getLivros().stream()
                        .map(Livro::getTitulo)
                        .toList();
                System.out.println("Livros: " + titulos);
                System.out.println("--------------------------");
            });
        }
    }

    private void listarLivrosPorIdioma() {
        System.out.println("""
                Digite 'es', 'en', 'fr' ou 'pt' para escolher o idioma e realizar a busca.
                es - (espanhol)
                en - (inglês)
                fr - (francês)
                pt - (português)
                --------------------------------------------------------------------------
                """);
        var idioma = leitura.nextLine();

        List<Livro> livros = livroRepository.findByIdioma(idioma);

        if (livros.isEmpty()) {
            System.out.println("\nNão existem livros nesse idioma no banco de dados.");
        } else {
            System.out.println("\n--- Livros no idioma '" + idioma + "' ---");
            livros.forEach(System.out::println);
        }
    }

    private void listarAutoresVivosNoAno() {
        System.out.println("Insira o ano que deseja pesquisar:");

        try {
            var ano = leitura.nextInt();
            leitura.nextLine(); // Consome o "Enter"

            List<Autor> autores = autorRepository.autoresVivosEmDeterminadoAno(ano);

            if (autores.isEmpty()) {
                System.out.println("\nNenhum autor vivo encontrado no ano de " + ano + " no nosso banco de dados.");
            } else {
                System.out.println("\n--- Autores vivos no ano de " + ano + " ---");
                autores.forEach(a -> {
                    System.out.println("Autor: " + a.getNome());
                    System.out.println("Nascimento: " + a.getAnoNascimento());
                    System.out.println("Falecimento: " + a.getAnoFalecimento());
                    System.out.println("--------------------------");
                });
            }
        } catch (Exception e) {
            System.out.println("\nAno inválido! Por favor, insira um número inteiro.");
            leitura.nextLine();
        }
    }

}