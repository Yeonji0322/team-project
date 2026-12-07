package interface_adapter.display_saved_tutors;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Browse Tutors View.
 */
public class DisplaySavedTutorsViewModel {
    private static final List<DisplaySavedTutorsViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "display saved tutors";

    private DisplaySavedTutorsState state = new DisplaySavedTutorsState();

    public DisplaySavedTutorsState getState() {
            return this.state;
        }

        public void setState(DisplaySavedTutorsState state) {
            this.state = state;
        }

        public void addListener(DisplaySavedTutorsViewModelListener listener) {
            listeners.add(listener);
        }

        public static void notifyStateChanged() {
            for (DisplaySavedTutorsViewModelListener listener : listeners) {
                listener.stateChanged();
            }
        }

    public String getViewName() {
        return VIEW_NAME;
    }
}
