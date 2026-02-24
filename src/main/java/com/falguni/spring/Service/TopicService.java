package com.falguni.spring.Service;

import com.falguni.spring.Controller.Topic;
import com.falguni.spring.Repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TopicService {

    @Autowired
    private TopicRepository topicRepository;

    public List<Topic> getAllTopics(){
        return topicRepository.findAll();
    }



    public void saveTopic(Topic topic){
        topicRepository.save(topic);

    }





}
