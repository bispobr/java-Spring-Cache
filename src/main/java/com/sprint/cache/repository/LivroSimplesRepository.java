package com.sprint.cache.repository;

import com.sprint.cache.model.Livro;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

@Component
public class LivroSimplesRepository implements LivroRepository {

    @Value("${cache.simulacao.atraso-ms:3000}")
    private long atrasoSimulacao;

    @Override
    @Cacheable("livro")
    public Livro getByIsbn(String isbn) {
        simulaServicoLento();
        return new Livro(isbn, "livro");
    }

    private void simulaServicoLento() {
        try {
            Thread.sleep(atrasoSimulacao);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("A simulação do serviço foi interrompida.", e);
        }
    }
}
