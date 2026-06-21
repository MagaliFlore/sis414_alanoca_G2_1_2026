package sis_414.practica5.service;

import sis_414.practica5.model.Pelicula;
import sis_414.practica5.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    public List<Pelicula> listarTodas() {
        return peliculaRepository.findAll();
    }

    public Optional<Pelicula> buscarPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    public Pelicula guardar(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    public Pelicula actualizar(Long id, Pelicula nuevosDatos) {
        return peliculaRepository.findById(id).map(pelicula -> {
            pelicula.setTitulo(nuevosDatos.getTitulo());
            pelicula.setDirector(nuevosDatos.getDirector());
            pelicula.setAnioLanzamiento(nuevosDatos.getAnioLanzamiento());
            pelicula.setGenero(nuevosDatos.getGenero());
            pelicula.setSinopsis(nuevosDatos.getSinopsis());
            return peliculaRepository.save(pelicula);
        }).orElse(null);
    }

    public boolean eliminar(Long id) {
        if (peliculaRepository.existsById(id)) {
            peliculaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}