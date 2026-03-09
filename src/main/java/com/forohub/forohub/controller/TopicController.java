package com.forohub.forohub.controller;

import com.forohub.forohub.dto.topic.CreateTopicRequest;
import com.forohub.forohub.dto.topic.TopicResponse;
import com.forohub.forohub.dto.topic.UpdateTopicRequest;
import com.forohub.forohub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicController {

    private final TopicService service;

    public TopicController(TopicService service) {
        this.service = service;
    }

    @PostMapping
    public TopicResponse create(@RequestBody @Valid CreateTopicRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<TopicResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TopicResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public TopicResponse update(@PathVariable Long id, @RequestBody @Valid UpdateTopicRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}