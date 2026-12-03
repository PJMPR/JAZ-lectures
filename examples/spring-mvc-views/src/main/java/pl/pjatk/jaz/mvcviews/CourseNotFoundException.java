package pl.pjatk.jaz.mvcviews;

public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(long id) {
        super("Nie znaleziono kursu o identyfikatorze " + id);
    }
}
