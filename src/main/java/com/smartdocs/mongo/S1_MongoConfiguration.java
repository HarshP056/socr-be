package com.smartdocs.mongo;

import com.smartdocs.constant.CollectionRegistry;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.mongo.MongoProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.core.convert.*;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = {"com.smartdocs.s1.repository"}, mongoTemplateRef = "s1MongoTemplate")
public class S1_MongoConfiguration {

    private final MongoCustomConversions customConversions;

    public S1_MongoConfiguration(@Qualifier(value = "customConversions") MongoCustomConversions customConversions) {
        this.customConversions = customConversions;
    }

    @Primary
    @Bean(name = "s1MongoProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.s1")
    MongoProperties getS1Props() {
        return new MongoProperties();
    }

    @Primary
    @Bean(name = "s1MongoTemplate")
    MongoTemplate s1MongoTemplate() {
        var dbFactory = s1MongoDatabaseFactory(getS1Props());
        var mongoConvertor = mappingMongoConverter(dbFactory);
        return new MongoTemplate(s1MongoDatabaseFactory(getS1Props()), mongoConvertor);
    }

    @Primary
    @Bean(name = "s1MongoDatabaseFactory")
    MongoDatabaseFactory s1MongoDatabaseFactory(MongoProperties mongo) {
        return new SimpleMongoClientDatabaseFactory(mongo.getUri());
    }

    private MappingMongoConverter mappingMongoConverter(MongoDatabaseFactory databaseFactory) {
        DbRefResolver dbRefResolver = new DefaultDbRefResolver(databaseFactory);
        MappingMongoConverter converter = new MappingMongoConverter(dbRefResolver, mappingContext());
        converter.setTypeMapper(new DefaultMongoTypeMapper(null));
        converter.setCustomConversions(customConversions);
        converter.afterPropertiesSet();
        return converter;
    }

    private MongoMappingContext mappingContext() {
        var mappingContext = new MongoMappingContext();
        mappingContext.setInitialEntitySet(CollectionRegistry.getS1Entities());
        mappingContext.setSimpleTypeHolder(customConversions.getSimpleTypeHolder());
        return mappingContext;
    }


}
