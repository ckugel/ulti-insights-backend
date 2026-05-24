import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminTeamsService {

    @Autowired
    private TeamsRepository teamsRepository;

    public Teams createTeam(Teams team) {
        return teamsRepository.save(team);
    }

    public Optional<Teams> getTeamById(Long id) {
        return teamsRepository.findById(id);
    }

    public Teams updateTeam(Long id, Teams teamDetails) {
        Teams existingTeam = teamsRepository.findById(id).orElseThrow(() -> new RuntimeException("Team not found"));
        
        // Construct a new Teams object from the provided data
        Teams updatedTeam = new Teams();
        updatedTeam.setId(existingTeam.getId()); // Assuming ID is immutable or should remain the same
        updatedTeam.setLeague(teamDetails.getLeague());
        updatedTeam.setTeamYears(teamDetails.getTeamYears());

        return teamsRepository.save(updatedTeam);
    }

    public void deleteTeam(Long id) {
        Teams team = teamsRepository.findById(id).orElseThrow(() -> new RuntimeException("Teams not found"));
        teamsRepository.delete(team);
    }

    public List<Teams> getAllTeams() {
        return teamsRepository.findAll();
    }
}
