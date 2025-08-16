package lectura_trabajo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "respuestas", uniqueConstraints = @UniqueConstraint(columnNames = {"idPregunta", "idGrupo"}))
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_pregunta")
    private Long idPregunta;

    @Column(name = "id_grupo")
    private Long idGrupo;

    private Boolean correcta;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getIdPregunta() { return idPregunta; }
    public void setIdPregunta(Long idPregunta) { this.idPregunta = idPregunta; }

    public Long getIdGrupo() { return idGrupo; }
    public void setIdGrupo(Long idGrupo) { this.idGrupo = idGrupo; }

    public Boolean getCorrecta() { return correcta; }
    public void setCorrecta(Boolean correcta) { this.correcta = correcta; }
}