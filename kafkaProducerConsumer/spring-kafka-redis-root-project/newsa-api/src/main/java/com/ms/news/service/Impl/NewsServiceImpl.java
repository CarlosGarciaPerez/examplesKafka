package com.ms.news.service.Impl;

import com.ms.news.repository.INewsRepository;
import com.ms.news.service.INewsService;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import static com.ms.news.utils.Constants.TOPIC_NAME;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements INewsService {

    private final KafkaTemplate<String,String> kafkaTemplate;
    private final INewsRepository inewsRepository;

    @Override
    public Mono<Void> publishToMessageBroker(String date) {
        ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC_NAME, null , date);
        return Mono.fromFuture(kafkaTemplate.send(record))
                .then();
    }

    @Override
    public Mono<Object> getNews(String date) {
        return inewsRepository.getNews(date)
                .flatMap(Mono::just)
                .switchIfEmpty(Mono.defer(() -> publishToMessageBroker(date)));
    }
}
