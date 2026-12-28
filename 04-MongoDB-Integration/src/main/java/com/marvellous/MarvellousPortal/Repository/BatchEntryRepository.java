package com.marvellous.MarvellousPortal.Repository;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

                                                                //Data //Primary key
public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId>
{
    //No need to write any code, CRUD methods are available by default
}
