package com.klef.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.model.Faculty;
import com.klef.repository.FacultyRepository;  // <-- Make sure this exists

@Service
public class FacultyServiceImpl implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public Faculty addFaculty(Faculty fac) {
        return facultyRepository.save(fac);
    }

    @Override
    public List<Faculty> viewAllFaculty() {
        return facultyRepository.findAll();
    }

    @Override
    public void deleteFaculty(String id) {
        facultyRepository.deleteById(id);
    }

    @Override
    public long countFaculty() {
        return facultyRepository.count();
 
	}

	@Override
	public String updateFaculty(Faculty fac) 
	{
		facultyRepository.save(fac);
		return "faculty Updated Sucessfully";
	}
}
