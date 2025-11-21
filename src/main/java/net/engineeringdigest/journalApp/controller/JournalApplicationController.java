//package net.engineeringdigest.journalApp.controller;
//
//import net.engineeringdigest.journalApp.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//
//@RestController
//@RequestMapping("/journal")
//public class JournalApplicationController {
//
//    @GetMapping("/health-check")
//    public String healthCheck(){
//        return "Ok";
//    }
//
//    HashMap<Long, JournalEntry> journalEntries = new HashMap<>();
//
//    @GetMapping
//    public List<JournalEntry> getAll(){
//      return new ArrayList<>(journalEntries.values());
//    }
//
//    @PostMapping
//    public String createEntry(@RequestBody JournalEntry myEntry){
//        journalEntries.put(myEntry.getId(),myEntry);
//        return "Ho gaya set.";
//    }
//
//    @GetMapping("/id/{myId}")
//    public JournalEntry getJournalEntityById(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//
//    @DeleteMapping("/id/{myId}")
//    public JournalEntry deleteJournalEntityById(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//
//    @PutMapping("/id/{myId}")
//    public JournalEntry updateJournalEntity(@PathVariable Long myId, @RequestBody JournalEntry myEntity){
//        return journalEntries.put(myId, myEntity);
//    }
//
//}

package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalApplicationController {

    @Autowired
    private JournalEntryService journalEntryService;


    HashMap<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntryService.getAll());
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry myEntry){
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return true;
    }

    @GetMapping("/id/{myId}")
    public JournalEntry getJournalEntityById(@PathVariable ObjectId myId){
        return journalEntryService.findById(myId).orElse(null);
    }

    @DeleteMapping("/id/{myId}")
    public boolean deleteJournalEntityById(@PathVariable ObjectId myId){
        journalEntryService.deleteById(myId);
        return true;
    }

    @PutMapping("/id/{myId}")
    public JournalEntry updateJournalEntity(@PathVariable ObjectId myId, @RequestBody JournalEntry newEntity){

        JournalEntry old = journalEntryService.findById(myId).orElse(null);

        if(old!=null){
            old.setTitle(newEntity.getTitle() !=null && !newEntity.getTitle().equals("") ? newEntity.getTitle() : old.getTitle());
            old.setContent(newEntity.getContent() !=null && !newEntity.getContent().equals("") ? newEntity.getContent() : old.getContent());
        }
        journalEntryService.saveEntry(old);
        return old;
    }

}
