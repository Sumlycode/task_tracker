package com.example.task_tracker;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/")
@AllArgsConstructor
public class TrackerController {

    private final TrackerService trackerService;

    @PostMapping("upsert")
    public ResponseEntity<String> upsertTask(@RequestBody TrackerReq req){
        return ResponseEntity.ok(trackerService.upsertTask(req));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id){
        return ResponseEntity.ok(trackerService.delete(id));
    }

    @PostMapping("status")
    public ResponseEntity<List<?>> getByStatus(@RequestBody SearchStatus req){
        return ResponseEntity.ok(trackerService.listTaskByStatus(req));
    }

    @GetMapping()
    public ResponseEntity<List<?>> get(){
        return ResponseEntity.ok(trackerService.istTask());
    }

}
