package gov.om.tra.it.demo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
public class Courses {
    int seq;
    String courseId;
    String courseName;
    Date createdData;
    Date updatedData;
    boolean isActive;

}
