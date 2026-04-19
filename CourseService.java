
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ) {


        if (page < 0) page = 0;


        if (sortBy == null || sortBy.trim().isEmpty()) {
            sortBy = "id";
        }


        if (direction == null) {
            direction = Sort.Direction.DESC;
        }


        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));


        Page<Course> coursePage = courseRepository.findAll(pageable);


        Page<CourseResponse> dtoPage = coursePage.map(course ->
                new CourseResponse(
                        course.getId(),
                        course.getTitle(),
                        course.getStatus()
                )
        );


        return PageResponse.<CourseResponse>builder()
                .items(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalItems(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .isLast(dtoPage.isLast())
                .build();
    }

    public List<CourseResponseV2> getAllCoursesV2() {
        return courseRepository.findAllCourseV2();
    }
}
