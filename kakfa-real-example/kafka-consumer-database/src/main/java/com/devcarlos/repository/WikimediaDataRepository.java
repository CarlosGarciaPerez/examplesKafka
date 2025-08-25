package com.devcarlos.repository;

import com.devcarlos.entity.WikimediaData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WikimediaDataRepository extends JpaRepository <WikimediaData, Long> {

}
