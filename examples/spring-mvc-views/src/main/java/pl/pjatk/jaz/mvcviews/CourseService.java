package pl.pjatk.jaz.mvcviews;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CourseService {
    private final Map<Long, Course> courses = new LinkedHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public CourseService() {
        add("Spring MVC od podstaw", "Podstawowy", 18, "Kontrolery, model, widoki i formularze Thymeleaf.");
        add("Spring Data JPA", "Średniozaawansowany", 24, "Encje, relacje, repozytoria i zapytania.");
        add("Testowanie aplikacji Spring", "Średniozaawansowany", 16, "Testy jednostkowe, MockMvc i testy integracyjne.");
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }

    public Course findById(long id) {
        Course course = courses.get(id);
        if (course == null) throw new CourseNotFoundException(id);
        return course;
    }

    public Course create(CourseForm form) {
        return add(form.getName(), form.getLevel(), form.getHours(), form.getDescription());
    }

    private Course add(String name, String level, int hours, String description) {
        long id = sequence.incrementAndGet();
        Course course = new Course(id, name, level, hours, description);
        courses.put(id, course);
        return course;
    }
}
