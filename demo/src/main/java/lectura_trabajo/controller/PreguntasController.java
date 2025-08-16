package lectura_trabajo.controller;


import lectura_trabajo.model.Pregunta;
import lectura_trabajo.repository.PreguntaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/preguntas")
public class PreguntasController {

    @Autowired
    private PreguntaRepository preguntaRepository;

    @GetMapping
    public String mostrarPreguntas(Model model) {
        model.addAttribute("pregunta", new Pregunta());
        model.addAttribute("preguntas", preguntaRepository.findAll());
        return "admin/preguntas";
    }

    @PostMapping
public String guardarPregunta(
    @RequestParam("pregunta") String preguntaTexto,
    @RequestParam(value = "pista", required = false) String pista,
    @RequestParam(value = "respuestaA", required = false) String respuestaA,
    @RequestParam(value = "respuestaB", required = false) String respuestaB,
    @RequestParam(value = "respuestaC", required = false) String respuestaC,
    @RequestParam(value = "respuestaD", required = false) String respuestaD,
    @RequestParam(value = "preguntaCorrecta", required = false) String preguntaCorrecta
) {
    Pregunta pregunta = new Pregunta();
    pregunta.setPregunta(preguntaTexto);
    pregunta.setPista(pista);
    pregunta.setRespuestaA(respuestaA);
    pregunta.setRespuestaB(respuestaB);
    pregunta.setRespuestaC(respuestaC);
    pregunta.setRespuestaD(respuestaD);
    pregunta.setPreguntaCorrecta(preguntaCorrecta);
    preguntaRepository.save(pregunta);
    return "redirect:/admin/preguntas";
}
}