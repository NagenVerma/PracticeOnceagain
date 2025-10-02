package com.example.Test.demo.Repository;

import com.example.Test.demo.entity.Entry;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
public interface JournalEntryRepository extends MongoRepository<Entry,String> {

}
