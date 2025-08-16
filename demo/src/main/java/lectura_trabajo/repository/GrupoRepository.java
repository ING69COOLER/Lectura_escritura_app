package lectura_trabajo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import lectura_trabajo.model.Grupo;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
    Grupo findByNombreGrupoAndContrasena(String nombreGrupo, String contrasena);
    boolean existsByNombreGrupo(String nombreGrupo);
    Grupo findByNombreGrupo(String nombreGrupo);
}