package com.learnflow.backend.controller;

import com.learnflow.backend.model.Course;
import com.learnflow.backend.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin("*")
public class CourseController {

    private final CourseRepository repo;

    public CourseController(CourseRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return repo.save(course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        repo.deleteById(id);
    }

 @PostConstruct
public void init() {

    if(repo.count() == 0) {

        repo.save(new Course(
                null,
                "Python for Beginners",
                "Programming",
                "Learn Python from scratch with projects",
                "10 Hours",
                "Beginner",
                "Sarah Chen",
                "Free"
        ));

        repo.save(new Course(
                null,
                "React Web Development",
                "Programming",
                "Build modern websites using React JS",
                "15 Hours",
                "Intermediate",
                "Alex Romero",
                "$49"
        ));

        repo.save(new Course(
                null,
                "UI UX Design Masterclass",
                "Design",
                "Learn UI UX principles and Figma design",
                "8 Hours",
                "Beginner",
                "Marcus Webb",
                "$39"
        ));

        repo.save(new Course(
                null,
                "Digital Marketing Essentials",
                "Marketing",
                "SEO, Social Media and Ads marketing course",
                "7 Hours",
                "Beginner",
                "Emma Liu",
                "$29"
        ));

        repo.save(new Course(
                null,
                "Machine Learning A-Z",
                "Data Science",
                "Introduction to ML algorithms and projects",
                "20 Hours",
                "Advanced",
                "Dr. Arjun Patel",
                "$99"
        ));

        repo.save(new Course(
                null,
                "Business Strategy & Entrepreneurship",
                "Business",
                "Learn startup growth and business planning",
                "9 Hours",
                "Intermediate",
                "James Okafor",
                "$59"
        ));
    }
}
}