package use_case.browse_tutors;

import java.util.List;
import java.util.Map;

public class BrowseTutorsOutputData {
    private final List<Map<String, Map<String, Object>>> filteredTutorsDisplayInfo;

    public BrowseTutorsOutputData(List<Map<String, Map<String, Object>>> filteredTutorsDisplayInfo) {
        this.filteredTutorsDisplayInfo = filteredTutorsDisplayInfo;
    }



    public String getTutorName(String username) {
        return filteredTutorsDisplayInfo.
    }
}
