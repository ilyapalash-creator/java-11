import org.junit.jupiter.api.Assertions;
import org.testng.annotations.Test;
import ru.netology.statistic.Epic;
import ru.netology.statistic.Meeting;
import ru.netology.statistic.SimpleTask;

public class TasksTest {

    @Test
    public void testSimpleTaskMatchesWhenTitleContainsQuery() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");
        Assertions.assertFalse(task.matches("Позвонить"));
    }

    @Test
    public void testSimpleTaskDoesNotMatchWhenTitleDoesNotContainQuery() {
        SimpleTask task = new SimpleTask(1, "Позвонить родителям");
        Assertions.assertFalse(task.matches("Купить"));
    }

    @Test
    public void testEpicMatchesWhenSubtaskContainsQuery() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Assertions.assertTrue(epic.matches("Молоко"));
    }

    @Test
    public void testEpicDoesNotMatchWhenNoSubtaskContainsQuery() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);
        Assertions.assertFalse(epic.matches("Мясо"));
    }

    @Test
    public void testMeetingMatchesWhenTopicContainsQuery() {
        Meeting meeting = new Meeting(555, "Выкатка 3й версии приложения",
                "Приложение НетоБанка", "Во вторник после обеда");
        Assertions.assertTrue(meeting.matches("версии"));
    }

    @Test
    public void testMeetingMatchesWhenProjectContainsQuery() {
        Meeting meeting = new Meeting(555, "Выкатка 3й версии приложения",
                "Приложение НетоБанка", "Во вторник после обеда");
        Assertions.assertTrue(meeting.matches("НетоБанка"));
    }

    @Test
    public void testMeetingDoesNotMatchWhenQueryNotFound() {
        Meeting meeting = new Meeting(555, "Выкатка 3й версии приложения",
                "Приложение НетоБанка", "Во вторник после обеда");
        Assertions.assertFalse(meeting.matches("Учеба"));
    }
}