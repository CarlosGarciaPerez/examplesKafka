package com.ms.worker_service.worker_service.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface INewsRepository {

    Mono<Boolean> saveNews (String date, Object newsObject) throws JsonProcessingException;


}
