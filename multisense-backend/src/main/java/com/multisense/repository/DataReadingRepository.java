package com.multisense.repository;

import com.multisense.model.DataReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DataReadingRepository extends JpaRepository<DataReading, Long> {
    List<DataReading> findByDeviceId(Long deviceId);
}
