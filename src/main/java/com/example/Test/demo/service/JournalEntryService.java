package com.example.Test.demo.service;

import com.example.Test.demo.Repository.JournalEntryRepository;
import com.example.Test.demo.entity.Entry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {
    @Autowired
    private JournalEntryRepository journalEntryRepository;


    public void saveEntry(Entry entry) {
        journalEntryRepository.save(entry);
    }

    public List<Entry> getAll() {
        return journalEntryRepository.findAll();
    }

    public Optional<Entry> getById(String id) {
        return journalEntryRepository.findById(id);
    }

    public void deleteById(String id) {
        journalEntryRepository.deleteById(id);
    }






}
