package use_case.save_tutor;

public class SaveTutorOutputData {
   private final String successMessage;

   public SaveTutorOutputData(String successMessage) {
       this.successMessage = successMessage;
   }

   public String getSuccessMessage() {
        return successMessage;
   }
}