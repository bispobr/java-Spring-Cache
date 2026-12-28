package com.sprint.cache;

import com.sprint.cache.model.Livro;
import com.sprint.cache.repository.LivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

@SpringBootTest(properties = "cache.simulacao.atraso-ms=0")
class CacheApplicationTests {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private CacheManager cacheManager;

    @BeforeEach
    void limparCache() {
        cacheManager.getCache("livro").clear();
    }

    @Test
    void deveReutilizarResultadoParaMesmoIsbn() {
        Livro primeiraConsulta = livroRepository.getByIsbn("978-0000000001");
        Livro segundaConsulta = livroRepository.getByIsbn("978-0000000001");

        assertEquals("978-0000000001", primeiraConsulta.getIsbn());
        assertSame(primeiraConsulta, segundaConsulta);
    }

    @Test
    void deveManterResultadosSeparadosParaIsbnsDiferentes() {
        Livro primeiroLivro = livroRepository.getByIsbn("978-0000000002");
        Livro segundoLivro = livroRepository.getByIsbn("978-0000000003");

        assertEquals("978-0000000002", primeiroLivro.getIsbn());
        assertEquals("978-0000000003", segundoLivro.getIsbn());
        assertNotSame(primeiroLivro, segundoLivro);
        assertSame(primeiroLivro, livroRepository.getByIsbn("978-0000000002"));
        assertSame(segundoLivro, livroRepository.getByIsbn("978-0000000003"));
    }
}
