import java.util.ArrayList;
import java.util.List;

// --- CLASSE LIVRO ---
class Livro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponivel;

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = true;
    }

    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public void exibirDetalhes() {
        String status = disponivel ? "Disponivel" : "Emprestado";
        System.out.println("-> " + titulo + " - Autor: " + autor + " [" + status + "]");
    }
}

// --- CLASSE BIBLIOTECA ---
class Biblioteca {
    private List<Livro> catalogo = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        this.catalogo.add(livro);
        System.out.println("Livro '" + livro.getTitulo() + "' adicionado.");
    }

    public void listarLivros() {
        System.out.println("\n--- Catalogo da Biblioteca ---");
        for (Livro livro : catalogo) {
            livro.exibirDetalhes();
        }
    }

    public void emprestarLivro(String tituloProcurado) {
        System.out.println("\nA tentar emprestar: '" + tituloProcurado + "'...");
        for (Livro livro : catalogo) {
            if (livro.getTitulo().equalsIgnoreCase(tituloProcurado)) {
                if (livro.isDisponivel()) {
                    livro.setDisponivel(false);
                    System.out.println("Sucesso! Livro emprestado.");
                    return;
                } else {
                    System.out.println("Erro: O livro ja esta emprestado.");
                    return;
                }
            }
        }
        System.out.println("Erro: Livro nao encontrado.");
    }
}

// --- CLASSE PRINCIPAL (O programa comeca aqui) ---
public class Main {
    public static void main(String[] args) {
        Biblioteca minhaBiblioteca = new Biblioteca();

        // Criando e adicionando livros no catálogo
        Livro l1 = new Livro("Clean Code", "Robert C. Martin", "12345");
        Livro l2 = new Livro("Java para Iniciantes", "Herbert Schildt", "67890");
        
        minhaBiblioteca.adicionarLivro(l1);
        minhaBiblioteca.adicionarLivro(l2);

        // Testando as funções no terminal
        minhaBiblioteca.listarLivros();
        minhaBiblioteca.emprestarLivro("Clean Code");
        minhaBiblioteca.listarLivros();
    }
}
