import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/teams")
public class AdminTeamsController {

    @Autowired
    private AdminTeamsService teamsService;

    @PostMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Teams> createTeam(@RequestBody Teams team) {
        return ResponseEntity.ok(teamsService.createTeam(team));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Teams> getTeamById(@PathVariable Long id) {
        return ResponseEntity.ok(teamsService.getTeamById(id).orElseThrow(() -> new RuntimeException("Teams not found")));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Teams> updateTeam(@PathVariable Long id, @RequestBody Teams teamDetails) {
        return ResponseEntity.ok(teamsService.updateTeam(id, teamDetails));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        teamsService.deleteTeam(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Teams>> getAllTeams() {
        return ResponseEntity.ok(teamsService.getAllTeams());
    }
}
