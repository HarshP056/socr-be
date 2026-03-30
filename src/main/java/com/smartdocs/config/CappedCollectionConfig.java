package com.smartdocs.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Slf4j
@Configuration
public class CappedCollectionConfig {

    @Autowired
    @Qualifier("socrMongoTemplate")
    private MongoTemplate socrMongoTemplate;

    private final MongoClient mongoClient;

    public CappedCollectionConfig(MongoTemplate mongoTemplate, MongoClient mongoClient) {
        this.socrMongoTemplate = mongoTemplate;
        this.mongoClient = mongoClient;
    }

    @Value("${spring.data.mongodb.socr.database}")
    private String socrDb;

    @PostConstruct
    public void initCappedCollections() {
        try{
            createCapped("channelExecutionLog");
            createCapped("channelLog");
            createCapped("exceptionLog");
            createCapped("exceptionLogDetail");
            createCapped("fileLogs");
            createCapped("initToOCRCronLog");
            createCapped("invoiceBufferLog");
            createCapped("springJobLog");
        } catch (Exception e) {
            log.error("Error initializing capped collections: ", e);
        }
    }

    private void createCapped(String collectionName) {
        MongoDatabase db = mongoClient.getDatabase(socrDb);

        boolean exists = socrMongoTemplate.collectionExists(collectionName);
        if (exists) {
            Document stats = db.runCommand(new Document("collStats", collectionName));
            boolean isCapped = stats.getBoolean("capped", true);

            if (!isCapped) {
                db.getCollection(collectionName).drop();
                db.createCollection(collectionName,
                        new CreateCollectionOptions()
                        .capped(true)
                        .sizeInBytes(524288000)
                        .maxDocuments(50000)
                );
                log.info("Converted to capped collection: " + collectionName);
            } else {
                log.info("Already capped: " + collectionName);
            }
        } else {
            db.createCollection(collectionName,
                    new CreateCollectionOptions()
                            .capped(true)
                            .sizeInBytes(524288000)
                            .maxDocuments(50000)
            );
            log.info("Created new capped collection: " + collectionName);
        }
    }
}
