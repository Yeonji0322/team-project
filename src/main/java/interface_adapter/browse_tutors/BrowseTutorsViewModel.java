package interface_adapter.browse_tutors;

import java.util.ArrayList;
import java.util.List;

/**
 * The View Model for the Browse Tutors View.
 */
public class BrowseTutorsViewModel {
    private static final List<BrowseTutorsViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "browse tutors";

    private BrowseTutorsState state = new BrowseTutorsState();

    public BrowseTutorsState getState() {
            return this.state;
        }

        public void setState(BrowseTutorsState state) {
            this.state = state;
        }

        public void addListener(BrowseTutorsViewModelListener listener) {
            listeners.add(listener);
        }

        public static void notifyStateChanged() {
            for (BrowseTutorsViewModelListener listener : listeners) {
                listener.stateChanged();
            }
        }
}
