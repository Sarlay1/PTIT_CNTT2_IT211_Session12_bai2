package com.example.session12_bai2;

    import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> getAll() {
        return courses;
    }

    public Course getById(Long id) {

        Course course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (course == null) {
            log.warn("Course not found with id {}", id);
        }

        return course;
    }

    public Course create(Course course) {

        course.setId(nextId++);
        courses.add(course);

        log.info("Created course: {}", course.getCourseName());

        return course;
    }

    public Course update(Long id, Course newCourse) {

        Course course = getById(id);

        if (course == null) {
            return null;
        }

        course.setCourseName(newCourse.getCourseName());
        course.setInstructor(newCourse.getInstructor());
        course.setDurationHours(newCourse.getDurationHours());
        course.setFee(newCourse.getFee());

        log.info("Updated course id {}", id);

        return course;
    }

    public boolean delete(Long id) {

        Course course = getById(id);

        if (course == null) {
            return false;
        }

        courses.remove(course);

        return true;
    }
}