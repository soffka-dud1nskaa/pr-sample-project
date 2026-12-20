Лабораторная работа № 8
Многопоточность в Java
Выполнила: Дудинская София
Группа: КБ-251
Цель работы
Изучить принципы многопоточности в Java, научиться создавать и запускать потоки, использовать синхронизацию, а также управлять потоками с помощью ExecutorService.
Задание 1. Создание потоков

Задание 2. Producer–Consumer

Задание 3. ExecutorService

Структура проекта:
EventThread.java
OddRunnable.java
Main.java
Order.java
ShoeWarehouse.java
ProducerConsumerMain.java
ExecutorShoeWarehouse.java
ExecutorServiceMain.java

Сборка проекта:
Для сборки проекта используется команда:
mvn clean package

Запуск программ:
1 задание:
mvn exec:java -Dexec.mainClass="org.example.Main"
2 задание:
mvn exec:java -Dexec.mainClass="org.example.ProducerConsumerMain"
3 задание:
mvn exec:java -Dexec.mainClass="org.example.ExecutorServiceMain"
