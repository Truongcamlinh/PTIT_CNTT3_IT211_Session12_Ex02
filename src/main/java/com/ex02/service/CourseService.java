package com.ex02.service;

import com.ex02.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private Long currentId = 1L;

    public CourseService() {
        courses.add(new Course(currentId++, "Java Web Service", "Nguyen Van A", 40, 2500000.0));
        courses.add(new Course(currentId++, "Spring Boot", "Tran Van B", 35, 3000000.0));
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public Optional<Course> getCourseById(Long id) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (course.isEmpty()) {
            log.warn("Không tìm thấy Course với id = {}", id);
        }

        return course;
    }

    public Course createCourse(Course course) {
        course.setId(currentId++);
        courses.add(course);

        log.info("Tạo mới Course thành công: id = {}, courseName = {}",
                course.getId(),
                course.getCourseName()
        );

        return course;
    }

    public Optional<Course> updateCourse(Long id, Course request) {
        Optional<Course> optionalCourse = getCourseById(id);

        if (optionalCourse.isEmpty()) {
            log.warn("Cập nhật thất bại. Không tìm thấy Course với id = {}", id);
            return Optional.empty();
        }

        Course course = optionalCourse.get();
        course.setCourseName(request.getCourseName());
        course.setInstructor(request.getInstructor());
        course.setDurationHours(request.getDurationHours());
        course.setFee(request.getFee());

        log.info("Cập nhật Course thành công: id = {}, courseName = {}",
                course.getId(),
                course.getCourseName()
        );

        return Optional.of(course);
    }

    public boolean deleteCourse(Long id) {
        boolean deleted = courses.removeIf(course -> course.getId().equals(id));

        if (!deleted) {
            log.warn("Xóa thất bại. Không tìm thấy Course với id = {}", id);
        }

        return deleted;
    }
}