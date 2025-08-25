package com.ms.worker_service.worker_service.service;

import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

public interface IMediaStackService {
    Mono<ResponseEntity<String>> sendRequest(String date);

}
