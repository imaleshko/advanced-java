# Поглиблене вивчення Java

Лабораторні роботи з дисципліни "Поглиблене вивчення Java"

## Структура

| Лабораторна      | Тема                                        | Зміст                                                                                       |
|------------------|---------------------------------------------|---------------------------------------------------------------------------------------------|
| [`lab1`](./lab1) | Патерн «Посередник» (Mediator)              | система керування складом (`Sensor`, `Light`, `Alarm`, `WarehouseMediator`)                 |
| [`lab2`](./lab2) | Функціональні інтерфейси та лямбда-вирази   | консольний пошук файлів за розширеннями зі статистикою (`Files.walk`)                       |
| [`lab3`](./lab3) | Stream API та Collectors                    | перетворення, групування, підрахунок і об'єднання колекцій                                  |
| [`lab4`](./lab4) | Модульне тестування (JUnit)                 | консольний трекер фінансів (`Tracker`, `ReportGenerator`) та юніт-тести                     |
| [`lab5`](./lab5) | Сервлети (Jakarta Servlet)                  | вебзастосунок для розв'язання систем лінійних рівнянь (`SolverServlet`, Commons Math)       |
| [`lab6`](./lab6) | JSP (JavaServer Pages)                      | багатосторінковий сайт-візитівка (`index.jsp`, `education.jsp`, `stack.jsp`, `contact.jsp`) |
| [`lab7`](./lab7) | Користувацькі JSP-теги                      | бібліотека тегів (`formatText`, `highlight`, `userBadge`) і tag-файл `header.tag`           |
| [`lab8`](./lab8) | JSP, сервлети та сесії (`HttpSession`)      | веб-калькулятор матриць (додавання, віднімання, множення, скаляр, транспонування)           |
| [`lab9`](./lab9) | Hibernate ORM та MySQL                      | вебщоденник із CRUD для журналів і записів (`Journal`, `Entry`, DAO, сервлети, JSP)         |

## Запуск

**lab1 – lab3:** консольні Maven-проєкти:

```bash
cd lab1
mvn compile
java -cp target/classes org.maleshko.Main
```

**lab4:** консольний трекер фінансів із юніт-тестами (JUnit):

```bash
cd lab4
mvn compile
java -cp target/classes org.maleshko.Main   # запуск програми
mvn test                                    # юніт-тести
```

**lab5 – lab8:** вебзастосунки (WAR) на Jakarta EE із Maven Wrapper (`mvnw`):

```bash
cd lab5
./mvnw package                              # збірка target/lab5-1.0.war
```

Зібраний `.war`-файл потрібно скопіювати в директорію `webapps/` сервера Apache Tomcat 11.

**lab9:** вебзастосунок із Hibernate ORM і MySQL. Потрібен запущений сервер MySQL (параметри підключення задано в [`Config.java`](./lab9/src/main/java/org/maleshko/lab9/config/Config.java): `localhost:3306/diary`, користувач `root`, пароль `password`; БД і таблиці створюються автоматично):

```bash
cd lab9
./mvnw package                              # збірка target/lab9-1.0.war
```

Далі розгорнути `target/lab9-1.0.war` на Apache Tomcat 11 аналогічно до `lab5 – lab8`.

## Вимоги

- Java 25+
- Maven 3.9+ (для `lab1 – lab4`; у `lab5 – lab9` є `mvnw`)
- Apache Tomcat 11+ (для `lab5 – lab9`)
- MySQL 9+ (для `lab9`)
