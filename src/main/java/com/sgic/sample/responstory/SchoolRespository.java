package com.sgic.sample.responstory;

import com.sgic.sample.entities.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRespository extends JpaRepository<School,Long> {

}
