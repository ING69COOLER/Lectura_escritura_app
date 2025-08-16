package lectura_trabajo.controller;

import lectura_trabajo.model.Grupo;
import lectura_trabajo.repository.GrupoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/grupos")
public class GruposController {

    @Autowired
    private GrupoRepository grupoRepository;

    @GetMapping
    public String mostrarGrupos(Model model) {
        model.addAttribute("grupo", new Grupo());
        model.addAttribute("grupos", grupoRepository.findAll());
        return "admin/grupos";
    }

    @PostMapping
    public String guardarGrupo(
        @RequestParam("nombreGrupo") String nombreGrupo,
        @RequestParam(value = "contrasena", required = false) String contrasena,
        Model model
    ) {
        if (grupoRepository.existsByNombreGrupo(nombreGrupo)) {
            model.addAttribute("grupo", new Grupo());
            model.addAttribute("grupos", grupoRepository.findAll());
            model.addAttribute("error", "El nombre de grupo ya existe.");
            return "admin/grupos";
        }
        Grupo grupo = new Grupo();
        grupo.setNombreGrupo(nombreGrupo);
        grupo.setContrasena(contrasena);
        grupoRepository.save(grupo);
        return "redirect:/admin/grupos";
    }
}