import java.util.Locale;
import java.util.Scanner;

public class HotelManagementSystem {

    public static void main(String[] args) {
        // Используем Locale.US для корректного ввода дробных чисел через точку
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        // ==========================================
        // БЛОК 1. Создание системы и объявление переменных
        // ==========================================
        // 3. Название гостиницы
        String hotelName = "Grand Astana Palace";

        // 4. Адрес и телефон гостиницы
        String hotelAddress = "пр. Мангилик Ел, 24, Астана";
        String hotelPhone = "+7 (7172) 55-01-90";

        // 5. Общее количество номеров
        int totalRooms = 120;

        // 6. Количество свободных номеров
        int availableRooms = 34;

        // 7. Рейтинг гостиницы (в таблице доп. требований указан float; если нужен double — можно заменить на double)
        float hotelRating = 4.8f;

        // 8. Категория гостиницы (например, A, B, C)
        char hotelCategory = 'A';

        // 9. Работает ли гостиница
        boolean isOpen = true;

        // 10. Вывод всех созданных переменных блока 1
        System.out.println("=== ИНФОРМАЦИЯ О ГОСТИНИЦЕ ===");
        System.out.println("Название гостиницы: " + hotelName);
        System.out.println("Адрес: " + hotelAddress);
        System.out.println("Телефон: " + hotelPhone);
        System.out.println("Всего номеров: " + totalRooms);
        System.out.println("Свободных номеров: " + availableRooms);
        System.out.println("Рейтинг: " + hotelRating);
        System.out.println("Категория: " + hotelCategory);
        System.out.println("Гостиница открыта: " + (isOpen ? "Да" : "Нет"));
        System.out.println();

        // ==========================================
        // БЛОК 2. Информация о клиентах
        // ==========================================
        // 11. ФИО / имя клиента
        String clientName = "Алихан Нурланов";

        // 12. Возраст клиента
        int clientAge = 26;

        // 13. Номер документа клиента (учебные тестовые данные)
        String clientPassport = "KZ04829174";

        // 14. Номер телефона клиента
        String clientPhone = "+7 (701) 412-88-19";

        // 15. Баланс клиента
        double clientBalance = 185000.0;

        // 16. Зарегистрирован ли клиент
        boolean isRegistered = true;

        // 17. Вывод информации о клиенте в виде анкеты
        System.out.println("=== АНКЕТА КЛИЕНТА ===");
        System.out.println("ФИО / Имя:        " + clientName);
        System.out.println("Возраст:          " + clientAge);
        System.out.println("Документ:         " + clientPassport);
        System.out.println("Телефон:          " + clientPhone);
        System.out.printf(Locale.US, "Баланс клиента:  %.2f%n", clientBalance);
        System.out.println("Зарегистрирован:  " + (isRegistered ? "Да" : "Нет"));
        System.out.println();

        // ==========================================
        // БЛОК 3. Информация о номерах гостиницы
        // ==========================================
        // 18. Номер комнаты
        int roomNumber = 408;

        // 19. Тип номера (Standard, Deluxe, Lux)
        String roomType = "Deluxe";

        // 20. Стоимость проживания за сутки
        double roomPrice = 35000.0;

        // 21. Этаж
        int roomFloor = 4;

        // 22. Наличие Wi-Fi
        boolean hasWiFi = true;

        // 23. Количество кроватей
        int bedCount = 2;

        // 24. Состояние номера (F — свободен, B — занят)
        char roomStatus = 'B';

        // Дополнительное поле из таблицы требований: идентификатор бронирования (long)
        long bookingId = 2026113000408L;

        System.out.println("=== ИНФОРМАЦИЯ О НОМЕРЕ ===");
        System.out.println("Номер комнаты:    " + roomNumber);
        System.out.println("Тип номера:       " + roomType);
        System.out.printf(Locale.US, "Цена за сутки:    %.2f%n", roomPrice);
        System.out.println("Этаж:             " + roomFloor);
        System.out.println("Наличие Wi-Fi:    " + (hasWiFi ? "Есть" : "Нет"));
        System.out.println("Кол-во кроватей:  " + bedCount);
        System.out.println("Статус номера:    " + roomStatus + (roomStatus == 'F' ? " (Свободен)" : " (Занят)"));
        System.out.println();

        // ==========================================
        // БЛОК 4. Финансовые расчёты и бронирование
        // ==========================================
        // 25. Количество дней проживания
        int daysOfStay = 4;

        // 26. Расчёт полной стоимости проживания
        double totalStayCost = roomPrice * daysOfStay;

        // 27. Размер скидки в процентах
        double discount = 10.0;

        // 28. Итоговая стоимость проживания с учётом скидки
        double discountAmount = totalStayCost * (discount / 100.0);
        double finalStayCost = totalStayCost - discountAmount;

        // 29. Внесённая оплата и остаток задолженности
        double paymentAmount = 90000.0;
        double remainingDebt = finalStayCost - paymentAmount;
        if (remainingDebt < 0) {
            remainingDebt = 0.0;
        }

        String bookingStatus = (remainingDebt == 0.0) ? "Оплачено полностью" : "Частично оплачено / Ожидает доплаты";

        // 30. Итоговый отчёт о бронировании
        System.out.println("==========================================");
        System.out.println("          ИТОГОВЫЙ ОТЧЁТ О БРОНИРОВАНИИ");
        System.out.println("==========================================");
        System.out.println("ID бронирования:         " + bookingId);
        System.out.println("Название гостиницы:     " + hotelName);
        System.out.println("ФИО клиента:             " + clientName);
        System.out.println("Номер комнаты:           " + roomNumber);
        System.out.println("Тип номера:              " + roomType);
        System.out.println("Количество дней:         " + daysOfStay);
        System.out.printf(Locale.US, "Стоимость за сутки:      %.2f%n", roomPrice);
        System.out.printf(Locale.US, "Стоимость проживания:    %.2f%n", totalStayCost);
        System.out.printf(Locale.US, "Размер скидки:           %.1f%%%n", discount);
        System.out.printf(Locale.US, "Итоговая сумма:          %.2f%n", finalStayCost);
        System.out.printf(Locale.US, "Внесённая оплата:        %.2f%n", paymentAmount);
        System.out.printf(Locale.US, "Остаток задолженности:   %.2f%n", remainingDebt);
        System.out.println("Статус бронирования:     " + bookingStatus);
        System.out.println("==========================================");

        scanner.close();
    }
}