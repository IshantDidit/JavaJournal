package com.pgs.journalProject.repository;

import com.pgs.journalProject.entity.Journal;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalRepository extends MongoRepository<Journal,String> {

}
