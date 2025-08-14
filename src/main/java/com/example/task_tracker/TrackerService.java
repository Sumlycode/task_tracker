package com.example.task_tracker;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TrackerService {

    List<TrackerModel> items = new ArrayList<>();

    public String upsertTask(TrackerReq req) {
        if (req.getId() != 0) {
            items.stream()
                    .filter(t -> t.getId().equals(req.getId()))
                    .forEach(t -> {
                        t.setStatus(req.getStatus());
                        t.setUpdateAt(new Date());
                    });
            return "Updated";
        } else {
            TrackerModel item = new TrackerModel();
            Long id = (long) (items.size() + 1);
            item.setId(id);
            item.setDescription(req.getDescription());
            item.setStatus("TODO");
            item.setCreateAt(new Date());
            items.add(item);
            return "Created";
        }
    }

    public String delete(Long id) {
        if (items.isEmpty()) {
            return "Items is empry";
        }
        Optional<TrackerModel> modelOpt = items.stream()
                .filter(t -> id.equals(t.getId())) // null-safe
                .findFirst();
        if (modelOpt.isPresent()) {
            items.remove(modelOpt.get());
            return "Deleted";
        } else {
            return "Id not found!";
        }
    }

    public List<TrackerModel> listTaskByStatus(SearchStatus req){
        switch (req.getStatus()){
            case "done", "in-progress", "todo":
                return items.stream().filter(t-> t.getStatus().equalsIgnoreCase(req.getStatus())).toList();
            default:
        }
        return new ArrayList<>();
    }

    public List<TrackerModel> istTask(){
        if (items.isEmpty()){
            return new ArrayList<>();
        }
        else {
            return items;
        }
    }

}
