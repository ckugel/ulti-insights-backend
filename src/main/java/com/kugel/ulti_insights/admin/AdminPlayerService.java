import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminPlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    public Player createPlayer(Player player) {
        return playerRepository.save(player);
    }

    public Optional<Player> getPlayerById(String id) {
        return playerRepository.findById(id);
    }

    public Player updatePlayer(String id, Player playerDetails) {
        Player existingPlayer = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Player not found"));
        
        // Construct a new Player object from the provided data
        Player updatedPlayer = new Player();
        updatedPlayer.setId(existingPlayer.getId()); // Assuming ID is immutable or should remain the same
        updatedPlayer.setPlayerName(playerDetails.getPlayerName());
        updatedPlayer.setTeamYears(playerDetails.getTeamYears());
        updatedPlayer.setEntries(playerDetails.getEntries());

        return playerRepository.save(updatedPlayer);
    }

    public void deletePlayer(String id) {
        Player player = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Player not found"));
        playerRepository.delete(player);
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }
}
