//package com.example.Test.demo.Controller;
//
//
////import com.example.Test.demo.entity.Entry;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.ArrayList;
////import java.util.HashMap;
////import java.util.List;
////import java.util.*;
////import java.util.Map;
////
////
////@org.springframework.web.bind.annotation.RestController
////@RequestMapping("/journal")
////public class RestController {
////
////    //using a map to store entries with their IDs
////    private Map<Long, Entry> entryMap = new HashMap<>();
////
////    //THIS IS A METHOD WITH THE HELO OF GET MAPPING ANNOTATION WE ACCESS THE METHOD VIA HTTP GET REQUEST
////    @GetMapping
////    public List<Entry> getAll() {
////        return new ArrayList<>(entryMap.values());
////    }
////
////    //here everythig is normal like use of boolean method we have to  learn about the
////    //ReqestMapping which is the intresting part
////    //what is does actually is to create
////    // is to take the request and convert into java object so that i can use fo that
////    @PostMapping
////    public boolean create(@RequestBody Entry myEntry ) {
////        entryMap.put(myEntry.getId(), myEntry);
////        return true;
////    }
////
////    //getbyid
////    @GetMapping("/id/{myId}")
////    public Entry getById(@PathVariable Long myId) {
////        return  entryMap.get(myId);
////    }
////
////    //updatebyid
////    @PutMapping("/id/{myId}")
////    public Entry updateById(@PathVariable Long myId,@RequestBody Entry myEntry) {
////        return entryMap.put(myId,myEntry);
////
////    }
////
////    //deleteby id
////    @DeleteMapping("/id/{myId}")
////    public Entry deleteById(@PathVariable Long myId) {
////        return entryMap.remove(myId);
////    }
////
////
////
////}
//
//
//import com.example.Test.demo.entity.Entry;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@org.springframework.web.bind.annotation.RestController
//public class RestController {
//
//   private Map<Long,Entry> entries = new HashMap<>();
//
//    @GetMapping
//    public List<Entry> getEntries () {
//        return new ArrayList<>(entries.values());
//    }
//
//    @PostMapping
//    public boolean createEntry(@RequestBody Entry myEntry) {
//        entries.put(myEntry.getId(), myEntry);
//        return true;
//    }
//
//    @GetMapping("/id/{myId}")
//    public Entry getEntries (@PathVariable Long myId) {
//        return entries.get(myId);
//    }
//
//    @DeleteMapping("id/{myId}")
//    public Entry deleteEntries (@PathVariable Long myId) {
//        return entries.remove(myId);
//    }
//
//    @PutMapping("id/{myId}")
//    public Entry updateEntries(@PathVariable Long myId,@RequestBody Entry myEntry) {
//        return entries.put(myId,myEntry);
//    }
//
//}