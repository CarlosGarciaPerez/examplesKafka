package com.ms.news.service;

import reactor.core.publisher.Mono;

public interface INewsService {

    Mono<Void> publishToMessageBroker (String date);
    Mono<Object> getNews (String date);

}
