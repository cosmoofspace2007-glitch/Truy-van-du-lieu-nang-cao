
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/v2")
    public ResponseEntity<ApiResponse<List<CourseResponseV2>>> getCoursesV2() {

        List<CourseResponseV2> result = courseService.getAllCoursesV2();

        ApiResponse<List<CourseResponseV2>> response =
                ApiResponse.<List<CourseResponseV2>>builder()
                        .status(true)
                        .message("Get courses V2 successfully")
                        .data(result)
                        .build();

        return ResponseEntity.ok(response);
    }
}
