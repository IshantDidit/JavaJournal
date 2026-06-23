package com.pgs.journalProject.controller;

import com.pgs.journalProject.entity.Journal;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/journal")
public class JournalController {

    public Journal createJournal(){

    }
}

// user request (Url or endpoint hit) -> controller -> service -> repository
