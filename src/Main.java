public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Cadastro de livros
        biblioteca.adicionarLivro(new Livro("Chiquinho", "Baltasar Lopes", 1947));
        biblioteca.adicionarLivro(new Livro("Hora di Bai", "Manuel Ferreira", 1962));
        biblioteca.adicionarLivro(new Livro("Os Flagelados do Vento Leste", "Manuel Lopes", 1946));
        biblioteca.adicionarLivro(new Livro("O Testamento do Senhor Napumoceno da Silva Araújo", "Germano Almeida", 1989));
        biblioteca.adicionarLivro(new Livro("Caderno de um Ilhéu", "Jorge Barbosa", 1935 ));
        biblioteca.adicionarLivro(new Livro("Cais-do-Sodré té Salamansa", "Orlanda Amarílis", 1991));

        // Cadastro de usuários
        biblioteca.adicionarUsuario(new Usuario("Marta Dongo", "USR001"));
        biblioteca.adicionarUsuario(new Usuario("Maria Silva", "USR002"));
        biblioteca.adicionarUsuario(new Usuario("João Pires", "USR003"));
        biblioteca.adicionarUsuario(new Usuario("Styven Lopes", "USR004"));
        biblioteca.adicionarUsuario(new Usuario("Fretson Rocha", "USR005"));
        biblioteca.adicionarUsuario(new Usuario("Francisca Da Cruz", "USR006"));

        // Listagem inicial
        System.out.println("\nLivros cadastrados:");
        biblioteca.listarLivros().forEach(System.out::println);

        System.out.println("\nUsuários cadastrados:");
        biblioteca.listarUsuarios().forEach(System.out::println);

        // Empréstimo de livro
        System.out.println("\nRealizando empréstimo do livro 'Chiquinho', 'Caderno de um Ilhéu'");
        biblioteca.emprestarLivro("Chiquinho", "USR001");
        biblioteca.emprestarLivro("Caderno de um Ilhéu", "USR005");
        biblioteca.emprestarLivro("Hora di Bia", "USR003");

        // Consultar disponibilidade
        System.out.println("\nConsultando disponibilidade do livro 'Chiquinho'");
        biblioteca.consultarDisponibilidade("Chiquinho");

        // Devolução de livro
        System.out.println("\nDevolvendo o livro 'Caderno de um Ilhéu'");
        biblioteca.devolverLivro("Caderno de um Ilhéu");

        // Listagem final
        System.out.println("\nLivros após devolução:");
        biblioteca.listarLivros().forEach(System.out::println);
    }
}
