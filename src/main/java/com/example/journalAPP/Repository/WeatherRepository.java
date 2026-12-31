package com.example.journalAPP.Repository;

import com.example.journalAPP.Entity.Apis;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WeatherRepository extends MongoRepository<Apis, ObjectId> {


//    SimpleMongoRepository
}
