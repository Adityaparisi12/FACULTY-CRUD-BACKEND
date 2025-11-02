package com.klef.service;

import java.util.List;
import com.klef.model.Faculty;

public interface FacultyService 
{
    Faculty addFaculty(Faculty fac);
    List<Faculty> viewAllFaculty();
    void deleteFaculty(String id);
    long countFaculty();  
    // optional but useful like in your ContactService
    String updateFaculty(Faculty fac);
}
