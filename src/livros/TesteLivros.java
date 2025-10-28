package livros;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TesteLivros {

	@Test
    public void testGettersESetters() {
        Livro livro = new Livro("Java Básico", 200, 50);

        assertEquals("Java Básico", livro.getTitulo());
        assertEquals(200, livro.getQtdPaginas());
        assertEquals(50, livro.getPaginasLidas());

        livro.setTitulo("Python Avançado");
        livro.setQtdPaginas(300);
        livro.setPaginasLidas(150);

        assertEquals("Python Avançado", livro.getTitulo());
        assertEquals(300, livro.getQtdPaginas());
        assertEquals(150, livro.getPaginasLidas());
    }

    @Test
    public void testVerificarProgressoComPaginas() {
        Livro livro = new Livro("Python Básico", 100, 25);

        ByteArrayOutputStream saidaCapturada = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(saidaCapturada));

        livro.verificarProgresso();

        System.setOut(originalOut); 

        String saida = saidaCapturada.toString();
        assertEquals(true, saida.contains("Você já leu 25,00% do livro \"Python Básico\"."));
    }

    @Test
    public void testVerificarProgressoSemPaginas() {
        Livro livro = new Livro("Livro Vazio", 0, 0);

        ByteArrayOutputStream saidaCapturada = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(saidaCapturada));

        livro.verificarProgresso();

        System.setOut(originalOut);

        String saida = saidaCapturada.toString();
        assertEquals(true, saida.contains("O livro não possui páginas definidas."));
    }

}
