package com.sanaa.uberBackend.repository;

import com.sanaa.uberBackend.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RideRepository extends MongoRepository<Ride, String> {
}
