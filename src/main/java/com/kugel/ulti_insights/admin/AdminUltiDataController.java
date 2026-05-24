import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/ultidata")
public class AdminUltiDataController {

    @Autowired
    private AdminUltiDataService ultiDataService;

    @PostMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UltiData> createUltiData(@RequestBody UltiData ultiData) {
        return ResponseEntity.ok(ultiDataService.createUltiData(ultiData));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UltiData> getUltiDataById(@PathVariable Long id) {
        return ResponseEntity.ok(ultiDataService.getUltiDataById(id).orElseThrow(() -> new RuntimeException("UltiData not found")));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UltiData> updateUltiData(@PathVariable Long id, @RequestBody UltiData ultiDataDetails) {
        return ResponseEntity.ok(ultiDataService.updateUltiData(id, ultiDataDetails));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUltiData(@PathVariable Long id) {
        ultiDataService.deleteUltiData(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UltiData>> getAllUltiData() {
        return ResponseEntity.ok(ultiDataService.getAllUltiData());
    }
}
