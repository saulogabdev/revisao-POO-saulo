import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== 1) ENUM =====");

        StatusLivro status = StatusLivro.DISPONIVEL;
        System.out.println("Status do livro: " + status);
        System.out.println();

        System.out.println("===== 2) RECORD =====");
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Livro livro2 = new Livro("O Hobbit", "J.R.R. Tolkien", 1937);

        System.out.println(livro1);
        System.out.println(livro2);
        System.out.println();

        System.out.println("===== 3) WRAPPER E AUTOBOXING =====");

        Integer paginas = 320;

        int x = paginas;
        System.out.println("Unboxing:  x = " + x);

        Integer numeroObjeto = 10;
        int numeroPrimitivo = numeroObjeto;
        numeroPrimitivo = numeroPrimitivo + 5;
        Integer resultado = numeroPrimitivo;
        System.out.println("Autoboxing/Unboxing -> resultado final: " + resultado);
        System.out.println();

        System.out.println("===== 4) COLLECTIONS =====");
        ArrayList<Livro> livros = new ArrayList<>();
        livros.add(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        livros.add(new Livro("1984", "George Orwell", 1949));
        livros.add(new Livro("O Hobbit", "J.R.R. Tolkien", 1937));
        livros.add(new Livro("Sapiens", "Yuval Noah Harari", 2015));
        livros.add(new Livro("Clean Code", "Robert C. Martin", 2008));

        System.out.println("Lista de livros:");
        for (Livro l : livros) {
            System.out.println(l);
        }

        

        System.out.println("===== 5) ITERATOR =====");
        Iterator<Livro> it = livros.iterator();
        while (it.hasNext()) {
            Livro l = it.next();
            if (l.ano() < 2015) {
                it.remove();
            }
        

        System.out.println("Livros publicados em 2015 ou depois:");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
        System.out.println();

        System.out.println("===== 6) GENERICS - ArrayList<int> =====");
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        System.out.println("ArrayList<Integer> corrigido: " + numeros);
        System.out.println();

        System.out.println("===== 7) TRATAMENTO DE EXCEÇÕES =====");
        Scanner scanner = new Scanner(System.in);
        int anoDigitado = 0;
        boolean entradaValida = false;

        while (!entradaValida) {
            System.out.print("Digite o ano de publicação do livro: ");
            String entrada = scanner.nextLine();
            try {
                anoDigitado = Integer.parseInt(entrada);
                entradaValida = true;
            } catch (NumberFormatException e) {
                System.out.println("Erro: valor inválido. Digite apenas números. Tente novamente.");
            }
        }
        System.out.println("Ano aceito: " + anoDigitado);
        System.out.println();

        System.out.println("===== 8) DATAS (LocalDate) =====");
        LocalDate hoje = LocalDate.now();
        System.out.println("Data atual: " + hoje);

        LocalDate dataPublicacao = LocalDate.of(anoDigitado, 1, 1);
        Period periodo = Period.between(dataPublicacao, hoje);
        System.out.println("O livro foi publicado há aproximadamente "
                + periodo.getYears() + " anos.");
        System.out.println();

        System.out.println("===== 9) ANNOTATIONS =====");
        Funcionario f = new Funcionario("Ana");
        System.out.println(f);

        System.out.println("===== 10) CLASSE GENÉRICA Biblioteca<T> =====");
        Biblioteca<Livro> bibLivros = new Biblioteca<>();
        bibLivros.adicionar(new Livro("Java Eficaz", "Joshua Bloch", 2018));
        bibLivros.adicionar(new Livro("Clean Architecture", "Robert C. Martin", 2017));
        System.out.println("Biblioteca de Livros:");
        bibLivros.listar();

        Biblioteca<String> bibTextos = new Biblioteca<>();
        bibTextos.adicionar("Texto A");
        bibTextos.adicionar("Texto B");
        System.out.println("Biblioteca de Strings (mesma classe, outro tipo):");
        bibTextos.listar();

        scanner.close();
    }
}

enum StatusLivro {
    DISPONIVEL,
    EMPRESTADO,
    MANUTENCAO
}

record Livro(String titulo, String autor, int ano) {
}

}