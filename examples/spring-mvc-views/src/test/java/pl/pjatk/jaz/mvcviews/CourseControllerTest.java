package pl.pjatk.jaz.mvcviews;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest({CourseController.class, HomeController.class})
@Import({CourseService.class, ViewExceptionHandler.class})
class CourseControllerTest {
    @Autowired MockMvc mockMvc;

    @Test
    void rendersCourseListWithModel() throws Exception {
        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(view().name("courses/list"))
                .andExpect(model().attribute("heading", "Dostępne kursy"))
                .andExpect(model().attribute("courses", hasSize(3)));
    }

    @Test
    void rendersCourseDetails() throws Exception {
        mockMvc.perform(get("/courses/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(view().name("courses/details"))
                .andExpect(model().attributeExists("course"));
    }

    @Test
    void redirectsAfterValidFormAndAddsFlashMessage() throws Exception {
        mockMvc.perform(post("/courses")
                        .param("name", "Architektura aplikacji")
                        .param("level", "Zaawansowany")
                        .param("hours", "20")
                        .param("description", "Warstwy, moduły i granice odpowiedzialności."))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/courses/4"))
                .andExpect(flash().attribute("message", "Kurs został dodany"));
    }

    @Test
    void returnsFormWithValidationErrors() throws Exception {
        mockMvc.perform(post("/courses")
                        .param("name", "")
                        .param("level", "Podstawowy")
                        .param("hours", "0")
                        .param("description", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("courses/form"))
                .andExpect(model().attributeHasFieldErrors("courseForm", "name", "hours", "description"));
    }

    @Test
    void rendersNotFoundPage() throws Exception {
        mockMvc.perform(get("/courses/{id}", 999))
                .andExpect(status().isNotFound())
                .andExpect(view().name("error/404"));
    }
}
