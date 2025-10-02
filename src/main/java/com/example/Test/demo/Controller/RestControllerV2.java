package com.example.Test.demo.Controller;


//import com.example.Test.demo.entity.Entry;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.*;
//import java.util.Map;
//
//
//@org.springframework.web.bind.annotation.RestController
//@RequestMapping("/journal")
//public class RestController {
//
//    //using a map to store entries with their IDs
//    private Map<Long, Entry> entryMap = new HashMap<>();
//
//    //THIS IS A METHOD WITH THE HELO OF GET MAPPING ANNOTATION WE ACCESS THE METHOD VIA HTTP GET REQUEST
//    @GetMapping
//    public List<Entry> getAll() {
//        return new ArrayList<>(entryMap.values());
//    }
//
//    //here everythig is normal like use of boolean method we have to  learn about the
//    //ReqestMapping which is the intresting part
//    //what is does actually is to create
//    // is to take the request and convert into java object so that i can use fo that
//    @PostMapping
//    public boolean create(@RequestBody Entry myEntry ) {
//        entryMap.put(myEntry.getId(), myEntry);
//        return true;
//    }
//
//    //getbyid
//    @GetMapping("/id/{myId}")
//    public Entry getById(@PathVariable Long myId) {
//        return  entryMap.get(myId);
//    }
//
//    //updatebyid
//    @PutMapping("/id/{myId}")
//    public Entry updateById(@PathVariable Long myId,@RequestBody Entry myEntry) {
//        return entryMap.put(myId,myEntry);
//
//    }
//
//    //deleteby id
//    @DeleteMapping("/id/{myId}")
//    public Entry deleteById(@PathVariable Long myId) {
//        return entryMap.remove(myId);
//    }
//
//
//
//}


import com.example.Test.demo.entity.Entry;
import com.example.Test.demo.service.JournalEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/journal")
public class RestControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;



    @GetMapping
    public List<Entry> getEntries () {
        return journalEntryService.getAll();
    }

    @PostMapping
    public boolean createEntry(@RequestBody Entry myEntry) {
        journalEntryService.saveEntry(myEntry);
        return true;
    }
 
    @GetMapping("/id/{myId}")
    public Entry getEntries (@PathVariable String myId) {
        return journalEntryService.getById(myId).orElse(null);
    }

    @DeleteMapping("id/{myId}")
    public boolean deleteEntries (@PathVariable String myId) {
        journalEntryService.deleteById(myId);
        return true;
    }

    @PutMapping("id/{myId}")
    public Entry updateEntries(@PathVariable String myId,@RequestBody Entry myEntry) {
        Entry old = journalEntryService.getById(myId).orElse(null);
        if(old != null) {
            old.setTitle(myEntry.getTitle() != null && !myEntry.getTitle().equals("")?myEntry.getTitle():old.getTitle());
            old.setContent(myEntry.getContent() != null && !myEntry.getContent().equals("")?myEntry.getContent():old.getContent());

        }
        journalEntryService.saveEntry(old);


        return old;
    }

}