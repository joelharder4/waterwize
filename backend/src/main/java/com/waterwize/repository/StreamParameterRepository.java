package com.waterwize.repository;

import com.waterwize.model.StreamParameter;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for accessing stream sample parameter records.
 */
public interface StreamParameterRepository extends JpaRepository<StreamParameter, Integer> {

    /**
     * Fetches all parameter records that match the code 'code'.
     */
    List<StreamParameter> findByParameterCode(String code);

}
