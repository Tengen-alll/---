import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА №2 - ОБЪЕКТНО-ОРИЕНТИРОВАННОЕ ПРОГРАММИРОВАНИЕ ===\n");

        boolean exit = false;

        while (!exit) {
            showMainMenu();
            int choice = getIntInputInRange(1, 7);

            switch (choice) {
                case 1:
                    demoTime();
                    break;
                case 2:
                    demoHouse();
                    break;
                case 3:
                    demoEmployees();
                    break;
                case 4:
                    demoExtendedEmployees();
                    break;
                case 5:
                    demoImmutableHouse();
                    break;
                case 6:
                    demoGun();
                    break;
                case 7:
                    exit = true;
                    System.out.println("Выход из программы...");
                    break;
            }

            if (choice != 7) {
                System.out.println("\nНажмите Enter чтобы продолжить...");
                scanner.nextLine();
                if (choice != 1) scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void showMainMenu() {
        System.out.println("ВЫБОР ЗАДАНИЙ:");
        System.out.println("1. Задание 1.4 - Время");
        System.out.println("2. Задание 1.5 - Дом");
        System.out.println("3. Задание 2.4 - Сотрудники и отделы");
        System.out.println("4. Задание 3.4 - Расширенные сотрудники");
        System.out.println("5. Задание 4.3 - Неизменяемый дом");
        System.out.println("6. Задание 5.1 - Пистолет");
        System.out.println("7. Выход");
        System.out.print("Выберите задание (1-7): ");
    }


    private static void demoTime() {
        System.out.println("\n=== ЗАДАНИЕ 1.4 - ВРЕМЯ ===");


        System.out.println("Стандартные примеры:");
        Time time1 = new Time(10);
        Time time2 = new Time(10000);
        Time time3 = new Time(100000);

        System.out.println("10 секунд: " + time1);
        System.out.println("10000 секунд: " + time2);
        System.out.println("100000 секунд: " + time3);

        // Простой ввод от пользователя
        System.out.println("\n--- ВВОД ПОЛЬЗОВАТЕЛЯ ---");
        System.out.println("Введите количество секунд для создания своего времени:");
        int seconds = getPositiveIntInput("секунды");
        Time userTime = new Time(seconds);
        System.out.println("Ваше время: " + userTime);
    }


    private static void demoHouse() {
        System.out.println("\n=== ЗАДАНИЕ 1.5 - ДОМ ===");

        // Стандартные примеры
        System.out.println("Стандартные примеры:");
        House house1 = new House(1);
        House house2 = new House(5);
        House house3 = new House(23);

        System.out.println(house1);
        System.out.println(house2);
        System.out.println(house3);

        System.out.println("\n--- ВВОД ПОЛЬЗОВАТЕЛЯ ---");
        System.out.println("Введите количество этажей для дома:");
        int floors = getPositiveIntInput("этажи");
        House userHouse = new House(floors);
        System.out.println("Созданный дом: " + userHouse);

        System.out.println("\nХотите изменить количество этажей? (да/нет)");
        String answer = scanner.next();
        if (answer.equalsIgnoreCase("да")) {
            System.out.println("Введите новое количество этажей:");
            int newFloors = getPositiveIntInput("этажи");
            userHouse.setFloors(newFloors);
            System.out.println("Обновленный дом: " + userHouse);
        }
    }

    private static void demoEmployees() {
        System.out.println("\n=== ЗАДАНИЕ 2.4 - СОТРУДНИКИ И ОТДЕЛЫ ===");

        System.out.println("Введите название отдела:");
        String deptName = getValidatedNameInput("название отдела");
        Department department = new Department(deptName);

        System.out.println("Введите количество сотрудников в отделе:");
        int empCount = getPositiveIntInput("количество сотрудников");

        for (int i = 0; i < empCount; i++) {
            System.out.println("Введите имя сотрудника " + (i + 1) + ":");
            String empName = getValidatedNameInput("имя сотрудника");
            new Employee(empName, department);
        }

        boolean bossAssigned = false;
        while (!bossAssigned) {
            System.out.println("Доступные сотрудники:");
            for (Employee emp : department.getEmployees()) {
                System.out.println("  - " + emp.getName());
            }

            System.out.println("Введите имя начальника отдела:");
            String bossName = getValidatedNameInput("имя начальника");

            Employee boss = findEmployeeByName(department, bossName);
            if (boss != null) {
                department.setBoss(boss);
                System.out.println("Начальник назначен: " + boss.getName());
                bossAssigned = true;
            } else {
                System.out.println("Сотрудник с таким именем не найден! Попробуйте еще раз.");
                System.out.println("Хотите выйти из назначения начальника? (да/нет)");
                String exitChoice = scanner.next();
                if (exitChoice.equalsIgnoreCase("да")) {
                    System.out.println("Начальник не назначен. Отдел будет без начальника.");
                    break;
                }
            }
        }

        System.out.println("\nИнформация о сотрудниках:");
        for (Employee emp : department.getEmployees()) {
            System.out.println(emp);
        }
    }

    private static void demoExtendedEmployees() {
        System.out.println("\n=== ЗАДАНИЕ 3.4 - РАСШИРЕННЫЕ СОТРУДНИКИ ===");

        Department itDepartment = new Department("IT");
        Employee petrov = new Employee("Петров", itDepartment);
        Employee kozlov = new Employee("Козлов", itDepartment);
        Employee sidorov = new Employee("Сидоров", itDepartment);
        itDepartment.setBoss(kozlov);

        System.out.println("Создан тестовый отдел 'IT' с сотрудниками:");
        for (Employee employee : itDepartment.getEmployees()) {
            System.out.println("  - " + employee.getName());
        }

        System.out.println("\nНачальник отдела: " + itDepartment.getBoss().getName());

        System.out.println("\nХотите добавить нового сотрудника? (да/нет)");
        String answer = scanner.next();
        if (answer.equalsIgnoreCase("да")) {
            System.out.println("Введите имя нового сотрудника:");
            String newEmpName = scanner.next();
            new Employee(newEmpName, itDepartment);

            System.out.println("\nОбновленный список сотрудников:");
            for (Employee employee : itDepartment.getEmployees()) {
                System.out.println("  - " + employee.getName());
            }
        }
    }

    private static void demoImmutableHouse() {
        System.out.println("\n=== ЗАДАНИЕ 4.3 - НЕИЗМЕНЯЕМЫЙ ДОМ ===");

        System.out.println("Стандартные примеры:");
        ImmutableHouse immutableHouse1 = new ImmutableHouse(2);
        ImmutableHouse immutableHouse2 = new ImmutableHouse(35);
        ImmutableHouse immutableHouse3 = new ImmutableHouse(91);

        System.out.println(immutableHouse1);
        System.out.println(immutableHouse2);
        System.out.println(immutableHouse3);

        System.out.println("\n--- ВВОД ПОЛЬЗОВАТЕЛЯ ---");
        System.out.println("Введите количество этажей для неизменяемого дома:");
        int floors = getPositiveIntInput("этажи");
        ImmutableHouse userImmutableHouse = new ImmutableHouse(floors);
        System.out.println("Созданный неизменяемый дом: " + userImmutableHouse);

        System.out.println("\nДемонстрация неизменяемости:");
        System.out.println("Создаем новый дом с другим количеством этажей...");
        ImmutableHouse newHouse = new ImmutableHouse(floors + 10);
        System.out.println("Новый дом: " + newHouse);
        System.out.println("Старый дом остался неизменным: " + userImmutableHouse);
    }

    private static void demoGun() {
        System.out.println("\n=== ЗАДАНИЕ 5.1 - ПИСТОЛЕТ ===");

        System.out.println("Выберите тип создания пистолета:");
        System.out.println("1 - С указанием количества патронов");
        System.out.println("2 - С патронами по умолчанию (5)");

        int choice = getIntInputInRange(1, 2);
        Gun gun;

        if (choice == 1) {
            System.out.println("Введите количество патронов:");
            int bullets = getPositiveIntInput("патроны");
            gun = new Gun(bullets);
        } else {
            gun = new Gun();
        }

        System.out.println("Создан: " + gun);

        System.out.println("\nСколько раз вы хотите выстрелить?");
        int shots = getPositiveIntInput("выстрелы");

        System.out.println("Стреляем " + shots + " раз:");
        for (int i = 0; i < shots; i++) {
            System.out.print("Выстрел " + (i + 1) + ": ");
            gun.shoot();
        }

        System.out.println("После стрельбы: " + gun);
    }

    // Вспомогательные методы для ввода с проверкой

    private static int getPositiveIntInput(String fieldName) {
        while (true) {
            try {
                System.out.print("Введите " + fieldName + ": ");
                int value = scanner.nextInt();
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Ошибка: значение должно быть неотрицательным!");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: введите целое число!");
                scanner.next();
            }
        }
    }

    private static int getIntInputInRange(int min, int max) {
        while (true) {
            try {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.printf("Ошибка: число должно быть от %d до %d! Повторите ввод: ", min, max);
                }
            } catch (Exception e) {
                System.out.print("Ошибка: введите целое число! Повторите ввод: ");
                scanner.next();
            }
        }
    }

    private static Employee findEmployeeByName(Department department, String name) {
        if (department == null || name == null) {
            return null;
        }

        String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();

        for (Employee emp : department.getEmployees()) {
            if (emp.getName().equalsIgnoreCase(formattedName)) {
                return emp;
            }
        }
        return null;
    }

    private static String getValidatedNameInput(String fieldName) {
        while (true) {
            try {
                System.out.print("Введите " + fieldName + ": ");
                String input = scanner.next().trim();


                if (!input.matches("[a-zA-Zа-яА-ЯёЁ]+")) {
                    System.out.println("Ошибка: " + fieldName + " должен содержать только буквы!");
                    continue;
                }

                if (input.isEmpty()) {
                    System.out.println("Ошибка: " + fieldName + " не может быть пустым!");
                    continue;
                }


                String formattedName = input.substring(0, 1).toUpperCase() +
                        input.substring(1).toLowerCase();

                return formattedName;

            } catch (Exception e) {
                System.out.println("Ошибка ввода! Попробуйте снова.");
                scanner.next(); // Очистка некорректного ввода
            }
        }
    }

    private static boolean isValidName(String name) {
        return name != null &&
                !name.trim().isEmpty() &&
                name.matches("[a-zA-Zа-яА-ЯёЁ]+");
    }

    private static String formatName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
}