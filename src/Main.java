import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println("ЗАДАНИЕ №1");
        task1();

        System.out.println("\nЗАДАНИЕ №2");
        task2();

        System.out.println("\nЗАДАНИЕ №3");
        task3();

        System.out.println("\nЗАДАНИЕ №4");
        task4();

        System.out.println("\nДОПОЛНИТЕЛЬНОЕ ЗАДАНИЕ (Автоцентр)");
        // Для демонстрации дополнительного задания создадим объект CarDealership и покажем работу методов
        CarDealership dealership = new CarDealership();
        // Наполним тестовыми данными
        fillDealership(dealership);

        System.out.println("Демонстрация методов автоцентра");
        // 1. Добавление
        // Попробуем добавить дубликат
        Car duplicate = new Car("VIN101", "Model S", "Tesla", 2022, 10000, 80000, CarType.ELECTRIC);
        System.out.println("Добавление дубликата (VIN101): " + dealership.addCar(duplicate) + " (ожидаем false)");

        // 2. Поиск по производителю
        System.out.println("\nМашины производителя 'Toyota':");
        dealership.findCarsByManufacturer("Toyota").forEach(System.out::println);

        // 3. Средняя цена по типу SUV
        System.out.printf("\nСредняя цена SUV: %.2f\n", dealership.averagePriceByType(CarType.SUV));

        // 4. Сортировка по году
        System.out.println("\nМашины, отсортированные по году (от новых к старым):");
        dealership.getCarsSortedByYear().forEach(System.out::println);

        // 5. Статистика по типам
        System.out.println("\nКоличество машин каждого типа:");
        dealership.countCarsByType().forEach((type, count) -> System.out.println(type + ": " + count));

        // 6. Самая старая и новая
        Car oldest = dealership.getOldestCar();
        Car newest = dealership.getNewestCar();
        System.out.println("\nСамая старая машина: " + (oldest != null ? oldest : "нет"));
        System.out.println("Самая новая машина: " + (newest != null ? newest : "нет"));

        //Запуск интерактивного меню
        //interactiveMenu(dealership);
    }

    //ЗАДАНИЕ №1
    private static void task1() {
        int[] years = new int[50];
        int currentYear = Year.now().getValue();
        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26); // от 2000 до 2025 включительно
        }

        System.out.println("Машины, выпущенные после 2015 года:");
        for (int year : years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }
        System.out.println();

        // Средний возраст
        int sumAge = 0;
        for (int year : years) {
            sumAge += (currentYear - year);
        }
        double avgAge = (double) sumAge / years.length;
        System.out.printf("Средний возраст авто: %.2f лет\n", avgAge);
    }

    //ЗАДАНИЕ №2
    private static void task2() {
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Audi A4", "Tesla Model 3",
                "Toyota Camry", "BMW X5", "Tesla Model S", "Honda Civic",
                "Tesla Cybertruck", "Ford Mustang"
        ));

        System.out.println("Исходный список (с дубликатами):");
        models.forEach(m -> System.out.print(m + ", "));
        System.out.println();

        // Удаление дубликатов с сохранением порядка
        Set<String> uniqueModels = new LinkedHashSet<>(models);
        List<String> distinctList = new ArrayList<>(uniqueModels);

        // Замена моделей, содержащих "Tesla"
        List<String> replacedList = distinctList.stream()
                .map(model -> model.contains("Tesla") ? "ELECTRO_CAR" : model)
                .collect(Collectors.toList());

        // Сортировка в обратном алфавитном порядке
        replacedList.sort(Collections.reverseOrder());

        System.out.println("После удаления дубликатов, замены Tesla и сортировки (обратный алфавитный):");
        replacedList.forEach(m -> System.out.print(m + ", "));
        System.out.println();

        // Сохранение в Set
        Set<String> finalSet = new TreeSet<>(Collections.reverseOrder());
        finalSet.addAll(replacedList);
        System.out.println("Сохранено в Set (обратный порядок): " + finalSet);
    }

    //ЗАДАНИЕ №3
    private static void task3() {
        // Создаём несколько машин
        Car car1 = new Car("VIN001", "Camry", "Toyota", 2020, 30000, 25000);
        Car car2 = new Car("VIN002", "X5", "BMW", 2018, 45000, 40000);
        Car car3 = new Car("VIN003", "Model 3", "Tesla", 2022, 15000, 55000);
        Car car4 = new Car("VIN001", "Corolla", "Toyota", 2021, 20000, 22000); // дубликат по VIN
        Car car5 = new Car("VIN004", "Mustang", "Ford", 2019, 60000, 35000);

        Set<Car> carSet = new HashSet<>();
        carSet.add(car1);
        carSet.add(car2);
        carSet.add(car3);
        carSet.add(car4); // не добавится
        carSet.add(car5);

        System.out.println("Размер HashSet (ожидается 4, т.к. car4 дубликат): " + carSet.size());
        System.out.println("Содержимое HashSet:");
        carSet.forEach(System.out::println);

        // Сортировка по году (от новых к старым) с помощью Comparable
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);
        System.out.println("\nСортировка по году (от новых к старым):");
        carList.forEach(System.out::println);
    }

    //ЗАДАНИЕ №4
    private static void task4() {
        // Создаём список машин
        List<Car> cars = Arrays.asList(
                new Car("V101", "Camry", "Toyota", 2020, 45000, 25000),
                new Car("V102", "X5", "BMW", 2019, 60000, 40000),
                new Car("V103", "Model 3", "Tesla", 2022, 12000, 55000),
                new Car("V104", "Corolla", "Toyota", 2021, 30000, 22000),
                new Car("V105", "Mustang", "Ford", 2018, 80000, 35000),
                new Car("V106", "A4", "Audi", 2023, 5000, 45000),
                new Car("V107", "Civic", "Honda", 2020, 70000, 20000),
                new Car("V108", "Model S", "Tesla", 2021, 25000, 80000)
        );

        // 1. Фильтр по пробегу < 50 000
        List<Car> filtered = cars.stream()
                .filter(c -> c.getMileage() < 50000)
                .collect(Collectors.toList());
        System.out.println("Машины с пробегом < 50 000 км:");
        filtered.forEach(System.out::println);

        // 2. Сортировка по цене по убыванию
        List<Car> sortedByPrice = cars.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .collect(Collectors.toList());
        System.out.println("\nСортировка по цене (по убыванию):");
        sortedByPrice.forEach(System.out::println);

        // 3. Топ-3 самые дорогие
        List<Car> top3 = cars.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("\nТоп-3 самые дорогие машины:");
        top3.forEach(System.out::println);

        // 4. Средний пробег всех машин
        double avgMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);
        System.out.printf("\nСредний пробег всех машин: %.2f км\n", avgMileage);

        // 5. Группировка по производителю
        Map<String, List<Car>> byManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        System.out.println("\nГруппировка по производителю:");
        byManufacturer.forEach((man, list) -> {
            System.out.println(man + ":");
            list.forEach(c -> System.out.println("  " + c));
        });
    }

    //Вспомогательный метод для наполнения автоцентра
    private static void fillDealership(CarDealership dealership) {
        dealership.addCar(new Car("VIN100", "Camry", "Toyota", 2020, 45000, 25000, CarType.SEDAN));
        dealership.addCar(new Car("VIN101", "RAV4", "Toyota", 2022, 15000, 30000, CarType.SUV));
        dealership.addCar(new Car("VIN102", "X5", "BMW", 2019, 60000, 40000, CarType.SUV));
        dealership.addCar(new Car("VIN103", "Model 3", "Tesla", 2022, 12000, 55000, CarType.ELECTRIC));
        dealership.addCar(new Car("VIN104", "Mustang", "Ford", 2018, 80000, 35000, CarType.COUPE));
        dealership.addCar(new Car("VIN105", "A4", "Audi", 2023, 5000, 45000, CarType.SEDAN));
        dealership.addCar(new Car("VIN106", "Civic", "Honda", 2020, 70000, 20000, CarType.HATCHBACK));
        dealership.addCar(new Car("VIN107", "Model S", "Tesla", 2021, 25000, 80000, CarType.ELECTRIC));
        dealership.addCar(new Car("VIN108", "F-150", "Ford", 2021, 30000, 45000, CarType.PICKUP));
        dealership.addCar(new Car("VIN109", "Escalade", "Cadillac", 2020, 40000, 70000, CarType.SUV));
    }

    //ИНТЕРАКТИВНОЕ МЕНЮ
    private static void interactiveMenu(CarDealership dealership) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== МЕНЮ АВТОЦЕНТРА =====");
            System.out.println("1. Добавить машину");
            System.out.println("2. Найти машины по производителю");
            System.out.println("3. Показать среднюю цену по типу");
            System.out.println("4. Показать все машины (сортировка по году)");
            System.out.println("5. Показать статистику по типам");
            System.out.println("6. Показать самую старую и новую машину");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("VIN: ");
                    String vin = scanner.nextLine();
                    System.out.print("Модель: ");
                    String model = scanner.nextLine();
                    System.out.print("Производитель: ");
                    String manufacturer = scanner.nextLine();
                    System.out.print("Год выпуска: ");
                    int year = scanner.nextInt();
                    System.out.print("Пробег: ");
                    int mileage = scanner.nextInt();
                    System.out.print("Цена: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Тип (SEDAN, SUV, ELECTRIC, HATCHBACK, COUPE, CONVERTIBLE, PICKUP): ");
                    String typeStr = scanner.nextLine().toUpperCase();
                    CarType type = null;
                    try {
                        type = CarType.valueOf(typeStr);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Неверный тип, будет установлен null");
                    }
                    Car car = new Car(vin, model, manufacturer, year, mileage, price, type);
                    boolean added = dealership.addCar(car);
                    System.out.println(added ? "Машина добавлена." : "Ошибка: дубликат по VIN или неверные данные.");
                }
                case 2 -> {
                    System.out.print("Введите производителя: ");
                    String man = scanner.nextLine();
                    List<Car> found = dealership.findCarsByManufacturer(man);
                    if (found.isEmpty()) {
                        System.out.println("Машин этого производителя нет.");
                    } else {
                        found.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    System.out.print("Введите тип (SEDAN, SUV, ELECTRIC, ...): ");
                    String typeStr = scanner.nextLine().toUpperCase();
                    try {
                        CarType type = CarType.valueOf(typeStr);
                        double avg = dealership.averagePriceByType(type);
                        System.out.printf("Средняя цена для %s: %.2f\n", type, avg);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Неверный тип.");
                    }
                }
                case 4 -> {
                    List<Car> sorted = dealership.getCarsSortedByYear();
                    if (sorted.isEmpty()) {
                        System.out.println("Список пуст.");
                    } else {
                        sorted.forEach(System.out::println);
                    }
                }
                case 5 -> {
                    Map<CarType, Long> stats = dealership.countCarsByType();
                    if (stats.isEmpty()) {
                        System.out.println("Нет машин с указанным типом.");
                    } else {
                        stats.forEach((type, count) -> System.out.println(type + ": " + count));
                    }
                }
                case 6 -> {
                    Car oldest = dealership.getOldestCar();
                    Car newest = dealership.getNewestCar();
                    System.out.println("Самая старая: " + (oldest != null ? oldest : "нет"));
                    System.out.println("Самая новая: " + (newest != null ? newest : "нет"));
                }
                case 0 -> {
                    System.out.println("Выход.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Неверный ввод.");
            }
        }
    }
}