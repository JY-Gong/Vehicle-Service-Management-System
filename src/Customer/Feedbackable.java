package Customer;

public interface Feedbackable {
    void submitComment(String appointmentId, String comment);
    void viewMyComments();
}
