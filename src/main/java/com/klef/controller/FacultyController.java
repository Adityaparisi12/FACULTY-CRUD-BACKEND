package com.klef.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.model.Faculty;
import com.klef.service.FacultyService;

@RestController
@RequestMapping("/faculty")
@CrossOrigin(origins = "*")  
public class FacultyController 
{
    @Autowired
    private FacultyService facultyService;


    @PostMapping("/add")
    public Faculty addFaculty(@RequestBody Faculty fac)
    {
        return facultyService.addFaculty(fac);
    }

  
    @GetMapping("/viewAll")
    public List<Faculty> viewAllFaculty()
    {
        return facultyService.viewAllFaculty();
    }

    
    @DeleteMapping("/delete/{id}")
    public String deleteFaculty(@PathVariable String id)
    {
        facultyService.deleteFaculty(id);
        return "Faculty with ID " + id + " deleted successfully.";
    }

   
    @GetMapping("/count")
    public long countFaculty()
    {
        return facultyService.countFaculty();
    }

    
    @PutMapping("/update")
    public String updateFaculty(@RequestBody Faculty fac)
    {
        return facultyService.updateFaculty(fac);
    }
}
