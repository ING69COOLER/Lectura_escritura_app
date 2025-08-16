package lectura_trabajo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import lectura_trabajo.model.Respuesta;
import java.util.List;

public interface RespuestaRepo extends JpaRepository<Respuesta, Long> {
    boolean existsByIdPreguntaAndIdGrupo(Long idPregunta, Long idGrupo);
    List<Respuesta> findByIdGrupo(Long idGrupo);
}