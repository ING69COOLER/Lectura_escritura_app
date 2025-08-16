package lectura_trabajo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import lectura_trabajo.model.Pregunta;

import java.util.List;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
    @Query("SELECT p FROM Pregunta p WHERE p.id NOT IN (SELECT r.idPregunta FROM Respuesta r WHERE r.idGrupo = :idGrupo)")
    List<Pregunta> findPreguntasNoRespondidasPorGrupo(@Param("idGrupo") Long idGrupo);

    @Query("SELECT p FROM Pregunta p")
    List<Pregunta> findAllPreguntas();

     @Query("SELECT p FROM Pregunta p WHERE p.id NOT IN " +
           "(SELECT r.idPregunta FROM Respuesta r WHERE r.idGrupo = :grupoId)")
    List<Pregunta> findPreguntasNoRespondidas(@Param("grupoId") Long grupoId);

}
