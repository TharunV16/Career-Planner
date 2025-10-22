
import java.time.LocalDate;

public class Goal {
    private String description;
    private LocalDate deadline;
    private String status;
    private int progress;

    public Goal(String description, LocalDate deadline, String status, int progress) {
        this.description = description;
        this.deadline = deadline;
        this.status = status;
        this.progress = progress;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public String toString() {
        return description + "|" + deadline + "|" + status + "|" + progress;
    }

    public String toDisplayString() {
        return "Goal: " + description + " | Deadline: " + deadline + " | Status: " + status + " | Progress: " + progress + "%";
    }
}
