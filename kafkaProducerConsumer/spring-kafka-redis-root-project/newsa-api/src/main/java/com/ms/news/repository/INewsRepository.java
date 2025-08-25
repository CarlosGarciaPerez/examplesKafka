package com.ms.news.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;


public interface INewsRepository {

    Mono<Object> getNews (String date);

}
