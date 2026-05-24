import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminTeamYearsService {

    @Autowired
    private TeamYearsRepository teamYearsRepository;

    public TeamYears createTeamYears(TeamYears teamYears) {
        return teamYearsRepository.save(teamYears);
    }

    public Optional<TeamYears> getTeamYearsById(Long id) {
        return teamYearsRepository.findById(id);
    }

    public TeamYears updateTeamYears(Long id, TeamYears teamYearsDetails) {
        TeamYears teamYears = teamYearsRepository.findById(id).orElseThrow(() -> new RuntimeException("TeamYears not found"));
        teamYears.setYearValue(teamYearsDetails.getYearValue());
        teamYears.setPlayers(teamYearsDetails.getPlayers());
        return teamYearsRepository.save(teamYears);
    }

    public void deleteTeamYears(Long id) {
        TeamYears teamYears = teamYearsRepository.findById(id).orElseThrow(() -> new RuntimeException("TeamYears not found"));
        teamYearsRepository.delete(teamYears);
    }

    public List<TeamYears> getAllTeamYears() {
        return teamYearsRepository.findAll();
    }
}
