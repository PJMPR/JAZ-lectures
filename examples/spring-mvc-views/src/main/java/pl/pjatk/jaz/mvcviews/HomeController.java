package pl.pjatk.jaz.mvcviews;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final CourseService courseService;

    public HomeController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/")
    String home(Model model) {
        model.addAttribute("courseCount", courseService.findAll().size());
        return "home";
    }
}
