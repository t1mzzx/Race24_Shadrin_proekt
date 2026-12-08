// Гонка: определяет и запоминает лидера
public class Race {
    private static final int HOURS = 24;

    private String leaderName = "";
    private int leaderDistance = 0;

    public void updateLeader(Car car) {
        int distance = HOURS * car.speed;
        if (distance > leaderDistance) {
            leaderName = car.name;
            leaderDistance = distance;
        }
    }

    public String getLeaderName() {
        return leaderName;
    }
}
