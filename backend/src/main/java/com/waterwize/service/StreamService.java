package com.waterwize.service;

import com.waterwize.model.Stream;
import com.waterwize.repository.StreamRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service class for managing steam data.
 */
@Service
public class StreamService {
    private StreamRepository repository;

    /**
     * Constructs an instance of StreamService.
     */
    @Autowired
    public StreamService(StreamRepository repository) {
        this.repository = repository;
    }

    /**
     * Retrieves a list of all stream records by site.
     */
    public List<Stream> getAllStreams() {
        return repository.findAll();
    }

    /**
     * Retrieves a list of all stream records that have recorded samples.
     */
    public List<Stream> getAllStreamsWithRecordedSamples() {
        return repository.findAllStationsWithRecords();
    }

    /**
     * Retrieves stream data for a specific site identified by its ID.
     */
    public Stream getStreamById(int id) {
        return repository.findById(id).orElse(null); // Returns null if not found
    }
}
