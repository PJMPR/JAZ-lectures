package pl.pjatk.jaz.mvcviews;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    String list(Model model) {
        model.addAttribute("heading", "Dostępne kursy");
        model.addAttribute("courses", courseService.findAll());
        return "courses/list";
    }

    @GetMapping("/{id}")
    String details(@PathVariable long id, Model model) {
        model.addAttribute("course", courseService.findById(id));
        return "courses/details";
    }

    @GetMapping("/new")
    String createForm(Model model) {
        model.addAttribute("courseForm", new CourseForm());
        return "courses/form";
    }

    @PostMapping
    String create(@Valid @ModelAttribute("courseForm") CourseForm form,
                  BindingResult bindingResult,
                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) return "courses/form";
        Course course = courseService.create(form);
        redirectAttributes.addFlashAttribute("message", "Kurs został dodany");
        return "redirect:/courses/" + course.id();
    }
}
