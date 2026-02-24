package com.falguni.spring.Controller;

import com.falguni.spring.Service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class TopicController {

    @Autowired
    private TopicService topicService;

    // localhost:8080/
    @RequestMapping("/")
    public String home() {
        return "Welcome to Course-API!";
    }

    // localhost:8080/topics
    @RequestMapping(value = "/topics", method = RequestMethod.GET)
    public List<Topic> getAllTopics() {
        return topicService.getAllTopics();
    }


    @RequestMapping(value = "/topics", method = RequestMethod.POST)
    public void saveTopic(@RequestBody Topic topic) {
        topicService.saveTopic(topic);
    }


}
