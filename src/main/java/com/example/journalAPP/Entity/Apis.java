package com.example.journalAPP.Entity;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Api_collection")
@Data
@Getter
@Setter
public class Apis {

    private String key;
    private String value;

}
