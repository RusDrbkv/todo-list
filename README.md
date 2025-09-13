# ToDo List Backend

Простой backend-проект ToDo-list на Java с использованием Spring Boot.

## Описание

Это учебный pet-project, реализующий базовый CRUD для задач (ToDo items) с использованием:
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (встроенная)
- Maven

## Функциональность

- ✅ Создание задач (title, description, status)
- ✅ Получение списка всех задач
- ✅ Получение задачи по ID
- ✅ Обновление задачи
- ✅ Удаление задачи
- ✅ Поиск задач по статусу
- ✅ Поиск задач по заголовку и описанию
- ✅ Валидация данных

## Структура проекта

```
src/
├── main/
│   ├── java/com/example/todolist/
│   │   ├── entity/
│   │   │   └── Task.java
│   │   ├── repository/
│   │   │   └── TaskRepository.java
│   │   ├── service/
│   │   │   └── TaskService.java
│   │   ├── controller/
│   │   │   └── TaskController.java
│   │   └── Application.java
│   └── resources/
│       └── application.properties
└── pom.xml
```

## Запуск проекта

### Требования
- Java 17 или выше
- Maven 3.6 или выше

### Команды для запуска

1. Клонируйте репозиторий и перейдите в директорию проекта:
```bash
cd todo-list
```

2. Запустите проект:
```bash
mvn spring-boot:run
```

3. Приложение будет доступно по адресу: http://localhost:8080

4. H2 Console доступна по адресу: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:tododb`
   - Username: `sa`
   - Password: `password`

## API Endpoints

### Базовые операции

#### 1. Получить все задачи
```bash
GET http://localhost:8080/api/tasks
```

#### 2. Получить задачу по ID
```bash
GET http://localhost:8080/api/tasks/{id}
```

#### 3. Создать новую задачу
```bash
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
    "title": "Изучить Spring Boot",
    "description": "Изучить основы Spring Boot и создать простой проект",
    "status": "PENDING"
}
```

#### 4. Обновить задачу
```bash
PUT http://localhost:8080/api/tasks/{id}
Content-Type: application/json

{
    "title": "Изучить Spring Boot (обновлено)",
    "description": "Изучить основы Spring Boot и создать простой проект",
    "status": "IN_PROGRESS"
}
```

#### 5. Удалить задачу
```bash
DELETE http://localhost:8080/api/tasks/{id}
```

### Дополнительные операции

#### 6. Получить задачи по статусу
```bash
GET http://localhost:8080/api/tasks/status/PENDING
GET http://localhost:8080/api/tasks/status/IN_PROGRESS
GET http://localhost:8080/api/tasks/status/COMPLETED
```

#### 7. Поиск задач по заголовку
```bash
GET http://localhost:8080/api/tasks/search/title?q=Spring
```

#### 8. Поиск задач по описанию
```bash
GET http://localhost:8080/api/tasks/search/description?q=изучить
```

## Примеры curl-запросов

### Создание задачи
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Купить молоко",
    "description": "Сходить в магазин и купить молоко",
    "status": "PENDING"
  }'
```

### Получение всех задач
```bash
curl -X GET http://localhost:8080/api/tasks
```

### Обновление задачи
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Купить кальян",
    "description": "Сходить в магазин и купить табак для кальяна",
    "status": "COMPLETED"
  }'
```

### Удаление задачи
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

## Статусы задач

- `PENDING` - Ожидает выполнения
- `IN_PROGRESS` - В процессе выполнения
- `COMPLETED` - Завершена

## Валидация

- `title` - обязательное поле, не может быть пустым
- `status` - обязательное поле, не может быть null
- `description` - необязательное поле

## Технические детали

- **База данных**: H2 (в памяти)
- **JPA Provider**: Hibernate
- **Валидация**: Bean Validation (Jakarta)
- **JSON**: Jackson (автоматически включен в Spring Boot)
- **CORS**: Настроен для всех источников (только для разработки)

## Сборка проекта

```bash
mvn clean compile
mvn clean package
```

JAR файл будет создан в директории `target/`.
