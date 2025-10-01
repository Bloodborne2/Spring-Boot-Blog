package br.senac.tads.dsw.dadospessoais.service;

import br.senac.tads.dsw.dadospessoais.model.Publicacao;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PublicacaoService {

    private final Map<Long, Publicacao> repositorio = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    public List<Publicacao> listar() {
        List<Publicacao> lista = new ArrayList<>(repositorio.values());
        // ordena por id para manter ordem de inserção previsível
        lista.sort(Comparator.comparing(Publicacao::getId));
        return lista;
    }

    public Publicacao salvar(Publicacao pub) {
        if (pub.getId() == null) {
            long id = seq.getAndIncrement();
            pub.setId(id);
        }
        repositorio.put(pub.getId(), pub);
        return pub;
    }

    public void limpar() {
        repositorio.clear();
        seq.set(1);
    }
}
