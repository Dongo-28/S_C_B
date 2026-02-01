import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;

public class Biblioteca {
    private final List<Livro> livros;
    private final List<Usuario> usuarios;
    private final ReentrantLock lock;

    public Biblioteca() {
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.lock = new ReentrantLock();
    }

    // Cadastro de livros
    public void adicionarLivro(Livro livro) {
        lock.lock();
        try {
            livros.add(livro);
            System.out.println("Livro cadastrado: " + livro);
        } finally {
            lock.unlock();
        }
    }

    // Cadastro de usuários
    public void adicionarUsuario(Usuario usuario) {
        lock.lock();
        try {
            usuarios.add(usuario);
            System.out.println("Usuário cadastrado: " + usuario);
        } finally {
            lock.unlock();
        }
    }

    // Empréstimo de livros
    public void emprestarLivro(String titulo, String userId) {
        lock.lock();
        try {
            Optional<Livro> livroOpt = livros.stream()
                    .filter(livro -> livro.getTitulo().equalsIgnoreCase(titulo) && livro.isDisponivel())
                    .findFirst();

            if (livroOpt.isPresent()) {
                livroOpt.get().setDisponivel(false);
                System.out.println("Livro emprestado: " + titulo + " para o usuário: " + userId);
            } else {
                System.out.println("Livro indisponível ou não encontrado: " + titulo);
            }
        } finally {
            lock.unlock();
        }
    }

    // Devolução de livros
    public void devolverLivro(String titulo) {
        lock.lock();
        try {
            Optional<Livro> livroOpt = livros.stream()
                    .filter(livro -> livro.getTitulo().equalsIgnoreCase(titulo) && !livro.isDisponivel())
                    .findFirst();

            if (livroOpt.isPresent()) {
                livroOpt.get().setDisponivel(true);
                System.out.println("Livro devolvido: " + titulo);
            } else {
                System.out.println("Livro não encontrado ou já está disponível: " + titulo);
            }
        } finally {
            lock.unlock();
        }
    }

    // Consulta de disponibilidade
    public void consultarDisponibilidade(String titulo) {
        lock.lock();
        try {
            Optional<Livro> livroOpt = livros.stream()
                    .filter(livro -> livro.getTitulo().equalsIgnoreCase(titulo))
                    .findFirst();

            if (livroOpt.isPresent()) {
                System.out.println("Disponibilidade do livro '" + titulo + "': " + (livroOpt.get().isDisponivel() ? "Disponível" : "Indisponível"));
            } else {
                System.out.println("Livro não encontrado: " + titulo);
            }
        } finally {
            lock.unlock();
        }
    }

    // Listagem de livros
    public List<Livro> listarLivros() {
        lock.lock();
        try {
            return new ArrayList<>(livros);
        } finally {
            lock.unlock();
        }
    }

    // Listagem de usuários
    public List<Usuario> listarUsuarios() {
        lock.lock();
        try {
            return new ArrayList<>(usuarios);
        } finally {
            lock.unlock();
        }
    }
}