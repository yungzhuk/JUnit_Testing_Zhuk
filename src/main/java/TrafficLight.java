public class TrafficLight {
    public String next(String current) {
        if (current == null || current.isEmpty()) {
            throw new IllegalArgumentException("Цвет не может быть null или пустым");
        }

        switch (current) {
            case "red": return "green";
            case "green": return "yellow";
            case "yellow": return "red";
            default: throw new IllegalArgumentException("Неизвестный цвет");
        }
    }
}
