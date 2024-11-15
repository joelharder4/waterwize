package com.waterwize.respository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.waterwize.model.Stream;
import com.waterwize.repository.StreamRepository;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.Year;
import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Temp.
 */
@ActiveProfiles("integration")
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class StreamRepositoryIntegrationTest {

    @Autowired
    private StreamRepository repository;

    private Stream createStream() {

        Stream stream = new Stream();

        stream.setId(5);
        stream.setLastUpdated(new Date());
        stream.setStation("4815162342");
        stream.setName("Lake Huron");
        stream.setLatitude(1.1f);
        stream.setLongitude(2.2f);
        stream.setLocationDescription("A Lake");
        stream.setFirstRecord(Year.now());
        stream.setLastRecord(Year.now());

        return stream;

    }

    @Test
    @Order(1)
    void fetchAllStreamsAndCount() {

        List<Stream> streams = repository.findAll();

        int numStreams = streams.size();

        assertEquals(numStreams, 0);

    }

    @Test
    @Order(2)
    void addNewStream() {

        Stream sample = createStream();

        repository.save(sample);

        List<Stream> streams = repository.findAll();

        int numStreams = streams.size();

        assertEquals(numStreams, 1);

    }

    @Test
    @Order(3)
    void deleteAllStreams() {

        repository.deleteAllInBatch();

        List<Stream> streams = repository.findAll();

        int numStreams = streams.size();

        assertEquals(numStreams, 0);

    }


}