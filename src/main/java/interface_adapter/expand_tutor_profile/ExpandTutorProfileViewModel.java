package interface_adapter.expand_tutor_profile;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Expand Tutor Profile View.
 */
public class ExpandTutorProfileViewModel {
    private static final List<ExpandTutorProfileViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "expand tutor profile";

    private ExpandTutorProfileState state = new ExpandTutorProfileState();

    public ExpandTutorProfileState getState() {
        return state;
    }

    public void setState(ExpandTutorProfileState state) {
        this.state = state;
    }

    public void addListener(ExpandTutorProfileViewModelListener listener) {
        listeners.add(listener);
    }

    public static void notifyStateChanged() {
        for (ExpandTutorProfileViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }

    public String getViewName() {
        return VIEW_NAME;
    }
}