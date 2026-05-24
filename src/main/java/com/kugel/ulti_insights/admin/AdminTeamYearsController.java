import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/teamyears")
public class AdminTeamYearsController {

    @Autowired
    private AdminTeamYearsService teamYearsService;

    @PostMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TeamYears> createTeamYears(@RequestBody TeamYears teamYears) {
        return ResponseEntity.ok(teamYearsService.createTeamYears(teamYears));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TeamYears> getTeamYearsById(@PathVariable Long id) {
        return ResponseEntity.ok(teamYearsService.getTeamYearsById(id).orElseThrow(() -> new RuntimeException("TeamYears not found")));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TeamYears> updateTeamYears(@PathVariable Long id, @RequestBody TeamYears teamYearsDetails) {
        return ResponseEntity.ok(teamYearsService.updateTeamYears(id, teamYearsDetails));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTeamYears(@PathVariable Long id) {
        teamYearsService.deleteTeamYears(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<TeamYears>> getAllTeamYears() {
        return ResponseEntity.ok(teamYearsService.getAllTeamYears());
    }
}
