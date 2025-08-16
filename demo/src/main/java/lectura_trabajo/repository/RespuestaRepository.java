package lectura_trabajo.repository;

import lectura_trabajo.model.Respuesta;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
    boolean existsByIdPreguntaAndIdGrupo(Long idPregunta, Long idGrupo);

    List<Respuesta> findByIdGrupo(Long idGrupo);
}
