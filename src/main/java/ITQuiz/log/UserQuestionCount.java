package ITQuiz.log;

public class UserQuestionCount {
    private long count;
    private int userId;
    private String username;

    public UserQuestionCount(long count, int userId, String username) {
        this.count = count;
        this.userId = userId;
        this.username = username;
    }

    public long getCount() {
        return count;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}
