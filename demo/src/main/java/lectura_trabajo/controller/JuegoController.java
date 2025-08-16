package lectura_trabajo.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpSession;
import lectura_trabajo.model.Grupo;
import lectura_trabajo.model.Pregunta;
import lectura_trabajo.model.Respuesta;
import lectura_trabajo.repository.GrupoRepository;
import lectura_trabajo.repository.PreguntaRepository;
import lectura_trabajo.repository.RespuestaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Controller
public class JuegoController {
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    private PreguntaRepository preguntaRepository;
    @Autowired
    private GrupoRepository grupoRepository;
    @Autowired
    private RespuestaRepository respuestaRepository;

    String ANSI_RESET = "\u001B[0m";
    String ANSI_YELLOW = "\u001B[33m";

    // Mostrar todos los links de preguntas en "/"
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("preguntas", preguntaRepository.findAll());
        return "home";
    }

    @GetMapping("/juego")
    public String seleccionarPregunta(Model model, HttpSession session) {
        Long grupoId = (Long) session.getAttribute("grupoId");
        if (grupoId == null)
            return "redirect:/";
        // No agregar preguntas al modelo
        model.addAttribute("grupo", grupoRepository.findById(grupoId).orElse(null));
        return "juego/seleccionar";
    }

    @GetMapping("/primera")
    public String irAPrimeraPregunta() {
        Pregunta primera = preguntaRepository.findAll()
                .stream()
                .sorted((a, b) -> a.getId().compareTo(b.getId()))
                .findFirst()
                .orElse(null);
        if (primera != null) {
            return "redirect:/juego/pregunta/" + primera.getId();
        } else {
            return "redirect:/juego";
        }
    }

    @GetMapping("/login")
    public String mostrarLoginGrupo(@RequestParam(required = false) Long preguntaId, Model model) {
        model.addAttribute("preguntaId", preguntaId);
        return "juego/login_grupo";
    }

    @PostMapping("/login")
    public String procesarLoginGrupo(
            @RequestParam String nombreGrupo,
            @RequestParam String contrasena,
            @RequestParam(required = false) Long preguntaId,
            HttpSession session,
            Model model) {
        Grupo grupo = grupoRepository.findByNombreGrupo(nombreGrupo);
        if (grupo != null && grupo.getContrasena().equals(contrasena)) {
            session.setAttribute("grupoId", grupo.getId());
            if (preguntaId != null) {
                // Cambia la redirección aquí:
                return "redirect:/pregunta/" + preguntaId;
            } else {
                return "redirect:/juego";
            }
        } else {
            model.addAttribute("error", "Nombre de grupo o contraseña incorrectos");
            model.addAttribute("preguntaId", preguntaId);
            return "juego/login_grupo";
        }
    }

    @GetMapping("/pregunta/{id}")
    public String mostrarPregunta(@PathVariable Long id, Model model, HttpSession session) {
        Long grupoId = (Long) session.getAttribute("grupoId");
        if (grupoId == null) {
            // Si no hay grupo logueado, pedir login
            return "redirect:/login?preguntaId=" + id;
        }
        // Si ya respondió, redirigir a resultado con mensaje
        if (respuestaRepository.existsByIdPreguntaAndIdGrupo(id, grupoId)) {
            model.addAttribute("yaRespondida", true);
            Optional<Pregunta> pregunta = preguntaRepository.findById(id);
            pregunta.ifPresent(p -> model.addAttribute("pregunta", p));
            return "juego/resultado";
        }
        Optional<Pregunta> pregunta = preguntaRepository.findById(id);
        if (pregunta.isEmpty())
            return "redirect:/juego";
        model.addAttribute("pregunta", pregunta.get());
        model.addAttribute("grupoId", grupoId);

        // Mostrar puntaje actual del grupo
        Optional<Grupo> grupoOpt = grupoRepository.findById(grupoId);
        grupoOpt.ifPresent(grupo -> model.addAttribute("puntaje", grupo.getPreguntasCorrectas()));

        return "juego/pregunta";
    }

    @PostMapping("/pregunta/{id}/responder")
    public String responderPregunta(
            @PathVariable Long id,
            @RequestParam String respuesta,
            HttpSession session,
            Model model) {
        Long grupoId = (Long) session.getAttribute("grupoId");
        if (grupoId == null)
            return "redirect:/";
        Optional<Pregunta> preguntaOpt = preguntaRepository.findById(id);
        Optional<Grupo> grupoOpt = grupoRepository.findById(grupoId);
        if (preguntaOpt.isEmpty() || grupoOpt.isEmpty())
            return "redirect:/juego";
        Pregunta pregunta = preguntaOpt.get();
        Grupo grupo = grupoOpt.get();

        // Verificar si ya respondió
        if (respuestaRepository.existsByIdPreguntaAndIdGrupo(id, grupoId)) {
            model.addAttribute("pregunta", pregunta);
            model.addAttribute("yaRespondida", true);
            return "juego/resultado";
        }

        boolean correcta = respuesta.equalsIgnoreCase(pregunta.getPreguntaCorrecta());
        // Registrar respuesta
        Respuesta r = new Respuesta();
        r.setIdPregunta(id);
        r.setIdGrupo(grupoId);
        r.setCorrecta(correcta);
        respuestaRepository.saveAndFlush(r);
        entityManager.clear();
        if (correcta) {
            grupo.setPreguntasCorrectas(grupo.getPreguntasCorrectas() + 1);
            grupoRepository.save(grupo);
        }

        String pista = obtenerPreguntaAleatoria(grupoId, model);
        model.addAttribute("pista", pista);

        model.addAttribute("correcta", correcta);
        model.addAttribute("pregunta", pregunta);
        return "juego/resultado";
    }

    public String obtenerPreguntaAleatoria(@RequestParam Long grupoId, Model model) {

        // Obtiene las preguntas que NO han sido respondidas por ese grupo

        List<Respuesta> respuestas = respuestaRepository.findByIdGrupo(grupoId);

        for (Respuesta respuesta : respuestas) {
            System.out.println(ANSI_YELLOW + respuesta.getIdGrupo() + respuesta.getIdPregunta()
                    + respuesta.getCorrecta() + ANSI_RESET);
        }

        List<Pregunta> preguntasDisponibles = preguntaRepository.findPreguntasNoRespondidas(grupoId);

        for (Pregunta pregunta : preguntasDisponibles) {
            System.out.println(ANSI_YELLOW + pregunta.getId() + "  " + pregunta.getPregunta() + "  "
                    + pregunta.getPista() + ANSI_RESET);
        }
        
        if (preguntasDisponibles.isEmpty()) {
            model.addAttribute("mensaje", "No hay más preguntas disponibles.");
            return "Ya no hay más preguntas disponibles.";
        }

        // Selecciona una pregunta aleatoria
        Random random = new Random();
        Pregunta preguntaSeleccionada = preguntasDisponibles.get(random.nextInt(preguntasDisponibles.size()));

        // Envía la pista al HTML

        return preguntaSeleccionada.getPista();
    }
}
