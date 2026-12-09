package com.madadipouya.redis.springdata.example.config

import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.json.JsonMapper
import org.springframework.context.annotation.Configuration

@Configuration
class ObjectMapperConfig {

    fun getObjectMapper() = JsonMapper.builder().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false).build()
}