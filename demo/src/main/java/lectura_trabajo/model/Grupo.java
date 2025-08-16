package lectura_trabajo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "grupos")
public class Grupo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_grupo", unique = true, nullable = false)
    private String nombreGrupo;

    private String contrasena;

    @Column(name = "preguntas_correctas")
    private Integer preguntasCorrectas = 0;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public Integer getPreguntasCorrectas() { return preguntasCorrectas; }
    public void setPreguntasCorrectas(Integer preguntasCorrectas) { this.preguntasCorrectas = preguntasCorrectas; }
}