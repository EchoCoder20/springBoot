package gov.om.tra.it.demo;

import lombok.Builder;
import lombok.Data;
import java.util.Date;

@Data
@Builder
public class Student {
    String id;
    String name;
    String address;
    Date createdData;
    Date updatedData;
    boolean isActive;
}
