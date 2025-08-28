package com.example.musicasfavoritas.service;

import com.example.musicasfavoritas.model.Musica;
import com.example.musicasfavoritas.repository.MusicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MusicaService {

    @Autowired
    private MusicaRepository repository;

    public List<Musica> listarTodas() {
        return repository.findAll();
    }

    public Musica buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Música não encontrada"));
    }

    public Musica salvar(Musica musica) {
        return repository.save(musica);
    }

    public Musica atualizar(Long id, Musica musicaAtualizada) {
        Musica musica = buscarPorId(id);
        musica.setTitulo(musicaAtualizada.getTitulo());
        musica.setArtista(musicaAtualizada.getArtista());
        musica.setGenero(musicaAtualizada.getGenero());
        return repository.save(musica);
    }

    public void deletar(Long id) {
        Musica musica = buscarPorId(id);
        repository.delete(musica);
    }
}