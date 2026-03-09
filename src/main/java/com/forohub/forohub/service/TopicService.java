package com.forohub.forohub.service;

import com.forohub.forohub.domain.topic.Topic;
import com.forohub.forohub.dto.topic.CreateTopicRequest;
import com.forohub.forohub.dto.topic.TopicResponse;
import com.forohub.forohub.dto.topic.UpdateTopicRequest;
import com.forohub.forohub.exception.BusinessException;
import com.forohub.forohub.repository.TopicRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    private final TopicRepository repository;

    public TopicService(TopicRepository repository) {
        this.repository = repository;
    }

    public TopicResponse create(CreateTopicRequest request) {
        if (repository.existsByTitleAndMessage(request.title(), request.message())) {
            throw new BusinessException("Ya existe un tópico con el mismo título y mensaje");
        }

        Topic topic = new Topic(
                request.title(),
                request.message(),
                request.author()
        );

        Topic saved = repository.save(topic);
        return new TopicResponse(saved);
    }

    public List<TopicResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(TopicResponse::new)
                .toList();
    }

    public TopicResponse findById(Long id) {
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));

        return new TopicResponse(topic);
    }

    public TopicResponse update(Long id, UpdateTopicRequest request) {
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));

        topic.update(request.title(), request.message(), request.status());

        Topic updated = repository.save(topic);
        return new TopicResponse(updated);
    }

    public void delete(Long id) {
        Topic topic = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con id: " + id));

        repository.delete(topic);
    }
}