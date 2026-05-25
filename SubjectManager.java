package bai1502;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SubjectManager<T extends Subject> {
    private List<T> subjects;

    public SubjectManager() {
        this.subjects = new ArrayList<>();
    }

    public void addSubject(T subject) {
        subjects.add(subject);
    }

    public void displayAll() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học đang trống.");
            return;
        }
        subjects.forEach(subject -> System.out.println(subject));
    }

    public boolean removeSubjectByCode(String code) {
        return subjects.removeIf(subject -> subject.getCode().equalsIgnoreCase(code));
    }

    public Optional<T> searchByName(String name) {
        return subjects.stream()
                .filter(subject -> subject.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst();
    }

    public List<T> filterByCreditsGreaterThan(int minCredits) {
        return subjects.stream()
                .filter(subject -> subject.getCredits() > minCredits)
                .collect(Collectors.toList());
    }
}