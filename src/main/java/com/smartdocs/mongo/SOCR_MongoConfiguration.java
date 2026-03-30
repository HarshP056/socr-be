package com.smartdocs.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.smartdocs.constant.CollectionRegistry;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.mongo.MongoProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.core.convert.*;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = {
        "com.smartdocs.repository","com.smartdocs.socr.repository","com.smartdocs.azureopenai.repository"}, mongoTemplateRef = "socrMongoTemplate")
public class SOCR_MongoConfiguration {

    @Value("${spring.data.mongodb.socr.uri}")
    private String connectionstring;

    private final MongoCustomConversions customConversions;

    public SOCR_MongoConfiguration(@Qualifier(value = "customConversions") MongoCustomConversions customConversions) {
        this.customConversions = customConversions;
    }

    @Bean(name = "socrMongoProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.socr")
    MongoProperties getSOCRProps() {
        return new MongoProperties();
    }

    @Bean(name = "socrMongoDatabaseFactory")
    MongoDatabaseFactory socrMongoDatabaseFactory(MongoProperties mongo) {
        return new SimpleMongoClientDatabaseFactory(mongo.getUri());
    }

    @Bean(name = "socrMongoTemplate")
    MongoTemplate synapseMongoTemplate() {
        var dbFactory = socrMongoDatabaseFactory(getSOCRProps());
        var mongoConvertor = mappingMongoConverter(dbFactory);
        return new MongoTemplate(socrMongoDatabaseFactory(getSOCRProps()), mongoConvertor);
    }

    @Bean(name = "socrMongoClient")
    public MongoClient mongoClient() {
        return MongoClients.create(connectionstring);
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
        var mappingContext =  new MongoMappingContext();
        mappingContext.setInitialEntitySet(CollectionRegistry.getSOCREntities());
        mappingContext.setSimpleTypeHolder(customConversions.getSimpleTypeHolder());
        mappingContext.setAutoIndexCreation(true);
        return mappingContext;
    }

}