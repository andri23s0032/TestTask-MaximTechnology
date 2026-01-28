Быстрый запуск
bash
cd taskmanager
java -jar target/taskmanager-0.0.1-SNAPSHOT.jar

API Endpoints
Основные операции
text
GET    /api/tasks              - Все задачи
GET    /api/tasks/{id}         - Задача по ID
POST   /api/tasks              - Создать задачу
PUT    /api/tasks/{id}         - Обновить задачу
DELETE /api/tasks/{id}         - Удалить задачу
PATCH  /api/tasks/{id}/toggle  - Переключить статус выполнения
Фильтрация
text
GET    /api/tasks/today        - Задачи на сегодня
GET    /api/tasks/week         - Задачи на неделю
GET    /api/tasks/month        - Задачи на месяц
GET    /api/tasks/filter?completed=true/false - По статусу выполнения

Создать задачу:
bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Новая задача","description":"Описание","dueDate":"2024-01-28T10:00:00"}'
Получить все задачи:
bash
curl http://localhost:8080/api/tasks
Переключить статус:
bash
curl -X PATCH http://localhost:8080/api/tasks/1/toggle