import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminUltiDataService {

    @Autowired
    private UltiDataRepository ultiDataRepository;

    public UltiData createUltiData(UltiData ultiData) {
        return ultiDataRepository.save(ultiData);
    }

    public Optional<UltiData> getUltiDataById(Long id) {
        return ultiDataRepository.findById(id);
    }

    public UltiData updateUltiData(Long id, UltiData ultiDataDetails) {
        UltiData existingUltiData = ultiDataRepository.findById(id).orElseThrow(() -> new RuntimeException("UltiData not found"));
        
        // Construct a new UltiData object from the provided data
        UltiData updatedUltiData = new UltiData();
        updatedUltiData.setId(existingUltiData.getId()); // Assuming ID is immutable or should remain the same
        updatedUltiData.setYearValue(ultiDataDetails.getYearValue());
        updatedUltiData.setPlayer(ultiDataDetails.getPlayer());

        return ultiDataRepository.save(updatedUltiData);
    }

    public void deleteUltiData(Long id) {
        UltiData ultiData = ultiDataRepository.findById(id).orElseThrow(() -> new RuntimeException("UltiData not found"));
        ultiDataRepository.delete(ultiData);
    }

    public List<UltiData> getAllUltiData() {
        return ultiDataRepository.findAll();
    }
}
