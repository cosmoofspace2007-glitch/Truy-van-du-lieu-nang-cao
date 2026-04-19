
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long>
{
    @Query("""
    SELECT new CourseResponseV2(
        c.id,
        c.title,
        c.status
    )
    FROM Course c
""")
    List<CourseResponseV2> findAllCourseV2();
}
