package com.kaiburr.tasks;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final Map<String, Task> store = Collections.synchronizedMap(new LinkedHashMap<>());
    // GET all or by id
    @GetMapping
    public ResponseEntity<?> getTasks(@RequestParam(required=false) String id, @RequestParam(required=false) String name){
        if(id!=null){
            Task t = store.get(id);
            if(t==null) return ResponseEntity.notFound().build();
            return ResponseEntity.ok(t);
        }
        if(name!=null){
            List<Task> out=new ArrayList<>();
            for(Task t: store.values()){
                if(t.getName()!=null && t.getName().toLowerCase().contains(name.toLowerCase())) out.add(t);
            }
            if(out.isEmpty()) return ResponseEntity.status(404).body("No tasks found");
            return ResponseEntity.ok(out);
        }
        return ResponseEntity.ok(store.values());
    }
    // PUT task (create/replace)
    @PutMapping
    public ResponseEntity<?> putTask(@RequestBody Task task){
        // basic validation: command should not contain suspicious characters like ';' or '&&' or '|' or 'wget' or 'curl'
        String cmd = task.getCommand()==null?"":task.getCommand();
        String[] forbidden = new String[]{";","&&","|","wget","curl","nc","rm -rf"};
        for(String f: forbidden) if(cmd.contains(f)) return ResponseEntity.badRequest().body("Command contains forbidden fragment: "+f);
        if(task.getId()==null || task.getId().isEmpty()) task.setId(UUID.randomUUID().toString());
        store.put(task.getId(), task);
        return ResponseEntity.ok(task);
    }
    // DELETE task
    @DeleteMapping
    public ResponseEntity<?> deleteTask(@RequestParam String id){
        Task t = store.remove(id);
        if(t==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("deleted");
    }
    // PUT TaskExecution - here we simulate execution
    @PutMapping("/execute")
    public ResponseEntity<?> execute(@RequestParam String id){
        Task t = store.get(id);
        if(t==null) return ResponseEntity.notFound().build();
        TaskExecution e = new TaskExecution();
        e.setStartTime(new Date());
        // simulate running command
        e.setOutput("Simulated output for command: "+t.getCommand());
        e.setEndTime(new Date());
        t.getTaskExecutions().add(e);
        return ResponseEntity.ok(e);
    }
}