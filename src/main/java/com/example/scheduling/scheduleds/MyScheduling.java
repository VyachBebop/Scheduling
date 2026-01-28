package com.example.scheduling.scheduleds;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;

@Configuration
@EnableScheduling
public class MyScheduling {

    int counter = 0;

//    Задача 1: Привет каждые 3 секунды
//    Условие: Создайте метод, который выводит в консоль "Привет, мир!" каждые 3 секунды используя fixedRate.

//    @Scheduled(fixedRate = 3000)// каждые 3 секунды
//    public void executeFixedRate() throws InterruptedException {
//        System.out.println("Привет, мир!");
//    }
/// ////////////////////////////////
//    Задача 2: Счетчик с задержкой
//    Условие: Создайте метод с счетчиком, который выполняется каждые 2 секунды ПОСЛЕ завершения предыдущего выполнения.
//    Первый запуск должен быть через 5 секунд после старта приложения.

//    @Scheduled(fixedDelay = 2000, initialDelay = 5000) // начальная задержка 5 сек
//    public void executeFixedDelay() throws InterruptedException {
//        System.out.println("Прошло 2 сек");
//    }
/// ////////////////////////////////
//    Задача 3: Ежедневная задача
//    Условие: Создайте задачу, которая выполняется каждый день в 08:00 утра и выводит "Доброе утро!".

//    @Scheduled(cron = "0 0 8 * * *")
//    public void executeQrafik(){
//        System.out.println("Доброе утро!");
//    }
/// ////////////////////////////////
//    Задача 4: Каждую минуту
//    Условие: Создайте метод, который выполняется в начале каждой минуты (на 0-й секунде) и выводит текущее время.

//    @Scheduled(cron = "0 * * * * *")
//    public void executeQrafik(){
//        LocalDateTime now = LocalDateTime.now();
//        System.out.println("Текущее время: " + now);
//    }
/// ////////////////////////////////
//    Задача 5: Каждые 30 секунд
//    Условие: Напишите задачу, которая срабатывает каждые 30 секунд (на 0-й и 30-й секунде каждой минуты) используя cron выражение.

//    @Scheduled(cron = "*/30 * * * * *")
//    public void executeQrafik(){
//        LocalDateTime now = LocalDateTime.now();
//        System.out.println("Текущее время: " + now);
//    }
/// ////////////////////////////////
//    Задача 6: Полночь
//    Условие: Создайте задачу, которая выполняется каждый день ровно в полночь (00:00:00).

//    @Scheduled(cron = "* * 0 * * *")
//    public void executeQrafik(){
//        LocalDateTime now = LocalDateTime.now();
//        System.out.println("Текущее время: " + now);
//    }
/// ////////////////////////////////
//    Задача 7: Рабочие часы
//    Условие: Напишите метод, который выполняется каждый час с 9:00 до 17:00 (включительно) каждый день.

//    @Scheduled(cron = "0 0 9-17 * * *")
//    public void executeQrafik(){
//        LocalDateTime now = LocalDateTime.now();
//        System.out.println("Текущее время: " + now);
//    }
/// ////////////////////////////////
//    Задача 8: Только понедельники
//    Условие: Создайте задачу, которая выполняется каждый понедельник в 10:00 и выводит "Начало рабочей недели!".

//    @Scheduled(cron = "0 0 10 * * 1")
//    public void executeQrafik(){
//        System.out.println("Начало рабочей недели!");
//    }
/// ////////////////////////////////
//    Задача 9: Конфигурируемое расписание
//    Условие: Создайте метод с cron выражением, которое читается из application.properties по ключу task.schedule.
//    В properties установите выполнение каждые 10 секунд.

//    @Scheduled(cron = "${my.task.cron}")
//    public void executeQrafik(){
//        System.out.println("Привет (каждые 10 сек)");
//    }
/// ////////////////////////////////
//    Задача 10: Первое число месяца
//    Условие: Напишите задачу, которая выполняется в 00:00 первого числа каждого месяца и выводит "Новый месяц начался!".

//      @Scheduled(cron = "0 0 0 1 * *")
//      public void executeQrafik(){
//        System.out.println("Новый месяц начался!");
//      }
/// ////////////////////////////////

//    Задача 11: Комбинированный счетчик
//    Условие: Создайте класс с двумя методами:
//
//    Первый выполняется каждые 2 секунды (fixedRate) и увеличивает счетчик
//    Второй выполняется каждые 5 секунд (fixedDelay) и выводит текущее значение счетчика

//        @Scheduled(fixedRate = 2000)// каждые 2 секунды увеличивает счетчик
//        public void executeFixedRate() throws InterruptedException {
//            System.out.println("Счетчик = " + counter++);
//        }
//
//        @Scheduled(fixedDelay = 5000)
//        public void executeFixedDelay() throws InterruptedException {
//            System.out.println(counter);
//        }

}

