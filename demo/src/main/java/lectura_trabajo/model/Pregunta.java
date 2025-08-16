package lectura_trabajo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "preguntas")
public class Pregunta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pregunta;
    private String pista;
    private String respuestaA;
    private String respuestaB;
    private String respuestaC;
    private String respuestaD;
    private String preguntaCorrecta;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPregunta() { return pregunta; }
    public void setPregunta(String pregunta) { this.pregunta = pregunta; }

    public String getPista() { return pista; }
    public void setPista(String pista) { this.pista = pista; }

    public String getRespuestaA() { return respuestaA; }
    public void setRespuestaA(String respuestaA) { this.respuestaA = respuestaA; }

    public String getRespuestaB() { return respuestaB; }
    public void setRespuestaB(String respuestaB) { this.respuestaB = respuestaB; }

    public String getRespuestaC() { return respuestaC; }
    public void setRespuestaC(String respuestaC) { this.respuestaC = respuestaC; }

    public String getRespuestaD() { return respuestaD; }
    public void setRespuestaD(String respuestaD) { this.respuestaD = respuestaD; }

    public String getPreguntaCorrecta() { return preguntaCorrecta; }
    public void setPreguntaCorrecta(String preguntaCorrecta) { this.preguntaCorrecta = preguntaCorrecta; }
}

