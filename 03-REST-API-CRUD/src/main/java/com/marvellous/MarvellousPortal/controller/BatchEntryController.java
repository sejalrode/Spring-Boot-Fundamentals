package com.marvellous.MarvellousPortal.controller;

import com.marvellous.MarvellousPortal.Entity.BatchEntry;
import org.springframework.web.bind.annotation.*;

import java.util.*;

//Rest API with CURD Operation

@RestController
@RequestMapping("/batches")
public class BatchEntryController
{
    private Map<Long, BatchEntry> batchentries = new HashMap<>();

    //HTTP : GET
    //R : Read
    //select * from batches;
    @GetMapping
    public List<BatchEntry> getAll() //return value list
    {
        return new ArrayList<>(batchentries.values());
    }

    //HTTP : POST
    //C : Create
    //insert into batches values(1,'PPA',25000);
    @PostMapping
    public boolean createEntry(@RequestBody BatchEntry myentry)
    {
        batchentries.put(myentry.getId(), myentry);
        return true;
    }

    //HTTP : GET
    //R : Read
    //select * from batches where id = 1;
    @GetMapping("/id/{myid}")
    public BatchEntry getBatchEntryById(@PathVariable Long myid)
    {
        return batchentries.get(myid);
    }

    //HTTP : DELETE
    //D : Delete
    //delete from batches where id = 1;
    @DeleteMapping("/id/{myid}")
    public BatchEntry deleteEntryById(@PathVariable Long myid)
    {
        return batchentries.remove(myid);
    }

    //HTTP : PUT
    //U : Update
    //update batches set fees = 30000 where id = 1;
    @PutMapping("/id/{myid}")
    public BatchEntry updateEntryById(@PathVariable Long myid, @RequestBody BatchEntry myentry)
    {
        return batchentries.put(myid, myentry);
    }

    @GetMapping("/name/{myname}")
    public BatchEntry getBatchEntryByName(@PathVariable String myname)
    {
        for (BatchEntry entry : batchentries.values())
        {
            if (entry.getName().equals(myname))
            {
                return entry;
            }
        }
        return null;
    }

    @GetMapping("/minfees")
    public BatchEntry getMinFees()
    {
        Iterator <BatchEntry> iobj1 =  batchentries.values().iterator();

        BatchEntry minfees = iobj1.next();

        while(iobj1.hasNext())
        {
            BatchEntry currentfees = iobj1.next();
            if(currentfees.getFees() < minfees.getFees())
            {
                minfees = currentfees;
            }
        }
        return minfees;
    }
    @GetMapping("/maxfees")
    public BatchEntry getMaxFees()
    {
        Iterator <BatchEntry> iobj1 =  batchentries.values().iterator();

        BatchEntry maxfees = iobj1.next();

        while(iobj1.hasNext())
        {
            BatchEntry currentfees = iobj1.next();
            if(currentfees.getFees() > maxfees.getFees())
            {
                maxfees = currentfees;
            }
        }
        return maxfees;
    }

}
