package pl.pjatk.jaz.mvcviews;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CourseForm {
    @NotBlank(message = "Podaj nazwę kursu")
    @Size(max = 80, message = "Nazwa może mieć najwyżej 80 znaków")
    private String name = "";

    @NotBlank(message = "Wybierz poziom")
    private String level = "Podstawowy";

    @Min(value = 1, message = "Kurs musi trwać co najmniej 1 godzinę")
    @Max(value = 120, message = "Kurs może trwać najwyżej 120 godzin")
    private int hours = 15;

    @NotBlank(message = "Dodaj krótki opis")
    @Size(max = 300, message = "Opis może mieć najwyżej 300 znaków")
    private String description = "";

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
