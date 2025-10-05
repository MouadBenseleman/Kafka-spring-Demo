package com.project.Kafka_spring_cloud_streams.events;

import java.util.Date;

public record pageEvent(String name, String user, Date date,long duration) {
}
