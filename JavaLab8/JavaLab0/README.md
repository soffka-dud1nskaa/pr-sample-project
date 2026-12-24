Лабораторная работа № 1
Выполнила:
Дудинская София, КБ-251

Тема: Основы программирования на Java.

Пакет: edu.course.lab01

Задания:
• 6.1–6.2 — структура программы и обработка аргументов командной строки.
• 6.3 — FizzBuzz.
• 6.4 — Reverse.
• 6.5 — Quadratic.
• 6.6 — Series.
• 6.7 — Palindrome.
• 6.8 — ручная компиляция и запуск.
• 6.9 — документация проекта.

Сборка
mkdir -p out
javac -encoding UTF-8 -d out src/edu/course/lab01/*.java
Запуск
java -cp out edu.course.lab01.Main
Примеры команд
java -cp out edu.course.lab01.Main fizzbuzz
java -cp out edu.course.lab01.Main reverse «make install»
java -cp out edu.course.lab01.Main quadratic 1 -3 2
java -cp out edu.course.lab01.Main series
java -cp out edu.course.lab01.Main palindrome «А роза упала на лапу Азора»