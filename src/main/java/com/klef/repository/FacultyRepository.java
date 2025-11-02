package com.klef.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.klef.model.Faculty;
@Repository

public interface FacultyRepository extends MongoRepository< Faculty, String>
{

}
