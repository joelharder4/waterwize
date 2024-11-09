package com.waterwize.controller;

import com.waterwize.model.Stream;
import com.waterwize.service.StreamService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for managing stream data.
 */
@RestController
public class StreamController {
    private StreamService service;

    /**
     * Instance of StreamController.
     */
    @Autowired
    public StreamController(StreamService service) {
        this.service = service;
    }

    /**
     * Retrieves a list of all stream records.
     */
    @GetMapping("/api/stream-quality-monitoring/streams")
    public List<Stream> getAllStreams() {
        return service.getAllStreams();
    }

    /**
     * Retrieves a list of all streams that have been sampled.
     */
    @GetMapping("/api/stream-quality-monitoring/streams/sampled")
    public List<Stream> getAllStreamsWithRecordedSamples() {
        return service.getAllStreamsWithRecordedSamples();
    }

    /**
     * Retrieves stream record by id.
     */
    @GetMapping("/api/stream-quality-monitoring/streams/{id}")
    public Stream getStreamById(@PathVariable int id) {
        return service.getStreamById(id);
    }
}
