package use_case.remove_saved_tutor;

public class RemoveSavedTutorOutputData {
   private final String successMessage;

   public RemoveSavedTutorOutputData(String successMessage) {
       this.successMessage = successMessage;
   }

   public String getSuccessMessage() {
        return successMessage;
   }
}