package com.learningplatform.enrollment.config;

import com.learningplatform.enrollment.kafka.EnrollmentEvent;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.*;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.kafka.core.*;

@Configuration
public class KafkaConfig {
    @Bean ProducerFactory<String, EnrollmentEvent> producerFactory(org.springframework.boot.autoconfigure.kafka.KafkaProperties props){
        var configs=new java.util.HashMap<String,Object>(props.buildProducerProperties());
        configs.put(org.apache.kafka.clients.producer.ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,StringSerializer.class);
        configs.put(org.apache.kafka.clients.producer.ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,JsonSerializer.class);
        return new DefaultKafkaProducerFactory<>(configs);
    }
    @Bean KafkaTemplate<String, EnrollmentEvent> kafkaTemplate(ProducerFactory<String, EnrollmentEvent> pf){return new KafkaTemplate<>(pf);}
    @Bean NewTopic courseEnrolledTopic(){return TopicBuilder.name("course-enrolled").partitions(3).replicas(1).build();}
    @Bean NewTopic lessonCompletedTopic(){return TopicBuilder.name("lesson-completed").partitions(3).replicas(1).build();}
    @Bean NewTopic courseCompletedTopic(){return TopicBuilder.name("course-completed").partitions(3).replicas(1).build();}
}
