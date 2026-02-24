package com.falguni.spring.Repository;

import com.falguni.spring.Controller.Topic;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface TopicRepository extends MongoRepository<Topic,String> {
}


