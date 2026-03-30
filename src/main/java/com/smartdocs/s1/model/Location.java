package com.smartdocs.s1.model;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;

import java.util.List;

@Document(collection = "Location")
@Getter
@Setter
@NoArgsConstructor
public class Location {
    @Id
    private String id;
    private String name;
    private Address address;
    private String description;
    private String imageUrl;  
    private String costCenter;
    private List<UserView> managers;
}