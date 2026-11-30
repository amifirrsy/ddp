import java.util.Locale;
import java.util.Scanner;

public class HotelManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        // ==========================================
        // БЛОК 1. Создание системы и объявление переменных
        // ==========================================
        System.out.print("Введите название гостиницы: ");
        String hotelName = scanner.nextLine();

        System.out.print("Введите адрес гостиницы: ");
        String hotelAddress = scanner.nextLine();

        System.out.print("Введите телефон гостиницы: ");
        String hotelPhone = scanner.nextLine();

        System.out.print("Введите общее количество номеров: ");
        int totalRooms = scanner.nextInt();

        System.out.print("Введите количество свободных номеров: ");
        int availableRooms = scanner.nextInt();

        System.out.print("Введите рейтинг гостиницы (например, 4.7): ");
        float hotelRating = scanner.nextFloat();

        System.out.print("Введите категорию гостиницы (A, B или C): ");
        char hotelCategory = scanner.next().charAt(0);

        System.out.print("Гостиница открыта? (true / false): ");
        boolean isOpen = scanner.nextBoolean();
        scanner.nextLine(); // очистка остатка строки

        System.out.println("\n=== ДАННЫЕ ГОСТИНИЦЫ ===");
        System.out.println("Название: " + hotelName);
        System.out.println("Адрес: " + hotelAddress);
        System.out.println("Телефон: " + hotelPhone);
        System.out.println("Всего номеров: " + totalRooms);
        System.out.println("Свободных номеров: " + availableRooms);
        System.out.println("Рейтинг: " + hotelRating);
        System.out.println("Категория: " + hotelCategory);
        System.out.println("Статус работы: " + (isOpen ? "Открыта" : "Закрыта"));

        // ==========================================
        // БЛОК 2. Информация о клиентах
        // ==========================================
        System.out.print("\nВведите ФИО клиента: ");
        String clientName = scanner.nextLine();

        System.out.print("Введите возраст клиента: ");
        int clientAge = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введите номер документа клиента: ");
        String clientPassport = scanner.nextLine();

        System.out.print("Введите телефон клиента: ");
        String clientPhone = scanner.nextLine();

        System.out.print("Введите баланс клиента: ");
        double clientBalance = scanner.nextDouble();

        System.out.print("Клиент зарегистрирован? (true / false): ");
        boolean isRegistered = scanner.nextBoolean();
        scanner.nextLine();

        System.out.println("\n=== АНКЕТА КЛИЕНТА ===");
        System.out.println("ФИО: " + clientName);
        System.out.println("Возраст: " + clientAge);
        System.out.println("Документ: " + clientPassport);
        System.out.println("Телефон: " + clientPhone);
        System.out.printf(Locale.US, "Баланс: %.2f%n", clientBalance);
        System.out.println("Регистрация: " + (isRegistered ? "Да" : "Нет"));

        // ==========================================
        // БЛОК 3. Информация о номерах гостиницы
        // ==========================================
        System.out.print("\nВведите номер комнаты: ");
        int roomNumber = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введите тип номера (Standard, Deluxe, Lux): ");
        String roomType = scanner.nextLine();

        System.out.print("Введите стоимость за сутки: ");
        double roomPrice = scanner.nextDouble();

        System.out.print("Введите этаж: ");
        int roomFloor = scanner.nextInt();

        System.out.print("Есть Wi-Fi? (true / false): ");
        boolean hasWiFi = scanner.nextBoolean();

        System.out.print("Введите количество кроватей: ");
        int bedCount = scanner.nextInt();

        System.out.print("Введите статус номера (F — свободен, B — занят): ");
        char roomStatus = Character.toUpperCase(scanner.next().charAt(0));

        System.out.print("Введите идентификатор бронирования (long): ");
        long bookingId = scanner.nextLong();

        // ==========================================
        // БЛОК 4. Финансовые расчёты и бронирование
        // ==========================================
        System.out.print("\nВведите количество дней проживания: ");
        int daysOfStay = scanner.nextInt();

        double totalStayCost = roomPrice * daysOfStay;

        System.out.print("Введите размер скидки (%): ");
        double discount = scanner.nextDouble();

        double finalStayCost = totalStayCost * (1.0 - discount / 100.0);

        System.out.print("Введите сумму внесённой оплаты: ");
        double paymentAmount = scanner.nextDouble();

        double remainingDebt = Math.max(0.0, finalStayCost - paymentAmount);
        String bookingStatus = (remainingDebt == 0.0) ? "Оплачено полностью" : "Требуется доплата";

        // Итоговый отчёт о бронировании
        System.out.println("\n==========================================");
        System.out.println("        ИТОГОВЫЙ ОТЧЁТ О БРОНИРОВАНИИ");
        System.out.println("==========================================");
        System.out.println("ID бронирования:       " + bookingId);
        System.out.println("Название гостиницы:   " + hotelName);
        System.out.println("ФИО клиента:           " + clientName);
        System.out.println("Номер комнаты:         " + roomNumber);
        System.out.println("Тип номера:            " + roomType);
        System.out.println("Дней проживания:       " + daysOfStay);
        System.out.printf(Locale.US, "Стоимость за сутки:    %.2f%n", roomPrice);
        System.out.printf(Locale.US, "Стоимость проживания:  %.2f%n", totalStayCost);
        System.out.printf(Locale.US, "Скидка:                %.1f%%%n", discount);
        System.out.printf(Locale.US, "Итоговая сумма:        %.2f%n", finalStayCost);
        System.out.printf(Locale.US, "Внесённая оплата:      %.2f%n", paymentAmount);
        System.out.printf(Locale.US, "Остаток задолженности: %.2f%n", remainingDebt);
        System.out.println("Статус бронирования:   " + bookingStatus);
        System.out.println("==========================================");

        scanner.close();
    }
}