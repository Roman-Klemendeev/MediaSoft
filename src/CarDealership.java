import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {
    private final List<Car> cars = new ArrayList<>();

    // Добавить машину (проверка дубликатов по VIN)
    public boolean addCar(Car car) {
        if (car == null) return false;
        // Проверяем, есть ли уже такой VIN
        boolean exists = cars.stream().anyMatch(c -> c.getVin().equals(car.getVin()));
        if (exists) {
            return false;
        }
        cars.add(car);
        return true;
    }

    // Найти все машины указанного производителя 
    public List<Car> findCarsByManufacturer(String manufacturer) {
        if (manufacturer == null) return Collections.emptyList();
        return cars.stream()
                .filter(c -> c.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    // Средняя цена машин определённого типа
    public double averagePriceByType(CarType type) {
        if (type == null) return 0.0;
        return cars.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }

    // Вернуть список машин, отсортированных по году выпуска
    public List<Car> getCarsSortedByYear() {
        return cars.stream()
                .sorted() // использует compareTo
                .collect(Collectors.toList());
    }

    // Статистика: количество машин каждого типа
    public Map<CarType, Long> countCarsByType() {
        return cars.stream()
                .filter(c -> c.getType() != null)
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }

    // Самая старая и самая новая машина
    public Car getOldestCar() {
        return cars.stream()
                .min(Comparator.comparingInt(Car::getYear))
                .orElse(null);
    }

    public Car getNewestCar() {
        return cars.stream()
                .max(Comparator.comparingInt(Car::getYear))
                .orElse(null);
    }

    // Геттер для списка
    public List<Car> getCars() {
        return new ArrayList<>(cars); // защитная копия
    }
}