import java.util.ArrayList;

// 1. Суперкласс
abstract class PlanItem {
    protected String title;
    protected String time;
    protected int estimatedMinutes;
    protected boolean isCompleted;

    public PlanItem(String title, String time, int estimatedMinutes) {
        this.title = title;
        this.time = time;
        this.estimatedMinutes = estimatedMinutes;
        this.isCompleted = false;
    }

    public void markAsCompleted() {
        this.isCompleted = true;
    }

    public abstract String getUrgency();

    public void displayInfo() {
        String status = isCompleted ? "[V] Выполнено" : "[ ] В процессе";
        System.out.println(getUrgency() + " | " + title + " | Время: " + time + " | Статус: " + status);
    }
}

// 2. Подклассы (Наследование)
class Assignment extends PlanItem {
    public Assignment(String title, String time, int duration) { super(title, time, duration); }
    @Override
    public String getUrgency() { return "СРОЧНО (Д/З)"; }
}

class ExamPreparation extends PlanItem {
    public ExamPreparation(String title, String time, int duration) { super(title, time, duration); }
    @Override
    public String getUrgency() { return "КРИТИЧНО (ЭКЗАМЕН)"; }
}

class ClubEvent extends PlanItem {
    public ClubEvent(String title, String time, int duration) { super(title, time, duration); }
    @Override
    public String getUrgency() { return "ОБЫЧНО (КЛУБ)"; }
}

// 3. Главный класс (должен называться так же, как файл — Main)
public class Main {
    public static void main(String[] args) {
        ArrayList<PlanItem> mySchedule = new ArrayList<>();

        // Полиморфизм в действии
        mySchedule.add(new Assignment("Лабораторная по Java", "10:00", 90));
        mySchedule.add(new ExamPreparation("Подготовка к ООП", "14:00", 180));
        mySchedule.add(new ClubEvent("Киноклуб", "19:00", 120));

        System.out.println("=== CAMPUS LIFE PLANNER 2.0 ===");
        for (PlanItem item : mySchedule) {
            item.displayInfo();
        }

        // Помечаем задачу как выполненную
        System.out.println("\n--- Обновление статуса ---");
        mySchedule.get(0).markAsCompleted();
        mySchedule.get(0).displayInfo();
    }
}