<div align="center">

# 📝 TodoList

### Современное веб-приложение для управления задачами

Полнофункциональное приложение для управления личными задачами с безопасной системой авторизации, современным интерфейсом и хранением данных в PostgreSQL.

<p>

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0-success?logo=springboot)
![Spring Security](https://img.shields.io/badge/Spring_Security-Enabled-green?logo=springsecurity)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue?logo=postgresql)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Template-darkgreen?logo=thymeleaf)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5-purple?logo=bootstrap)
![License](https://img.shields.io/badge/License-MIT-blue)

</p>

</div>

---

# 📖 О проекте

**TodoList** — это современное веб-приложение, разработанное с использованием **Spring Boot**, предназначенное для управления личными задачами.

Проект реализует полноценную систему регистрации и авторизации пользователей, защищённую с помощью **Spring Security**, а также предоставляет удобный интерфейс для создания, редактирования и управления задачами.

Каждый пользователь работает только со своими задачами, что обеспечивает изоляцию данных и безопасность приложения.

---

# ✨ Основные возможности

## 👤 Пользователи

- 🔐 Регистрация новых пользователей
- 🔑 Авторизация
- 🔒 Хеширование паролей с BCrypt
- 👤 Персональные аккаунты

---

## ✅ Управление задачами

- ➕ Создание новой задачи
- 📋 Просмотр списка задач
- ✏️ Редактирование задач
- 🗑 Удаление задач
- ✔ Изменение статуса выполнения
- 📊 Сортировка выполненных и невыполненных задач
- 👤 Привязка каждой задачи к пользователю

---

## 📅 Для каждой задачи хранится

- Название
- Описание
- Приоритет
- Статус
- Дата создания
- Дата окончания
- Флаг выполнения
- Владелец задачи

---

# 🛠 Используемые технологии

## Backend

- Java 17
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate

## Frontend

- Thymeleaf
- Bootstrap 5
- HTML5
- CSS3

## База данных

- PostgreSQL

## Сборка проекта

- Maven

---

# 🏗 Архитектура приложения

```text
                   Browser
                      │
                      ▼
              Spring Security
                      │
                      ▼
                Spring MVC
                      │
      ┌───────────────┴────────────────┐
      ▼                                ▼
 AuthController                 TaskController
      │                                │
      ▼                                ▼
 UserService                    TaskService
      │                                │
      ▼                                ▼
 UserRepository                TaskRepository
               │
               ▼
          PostgreSQL
```

---

# 🗄 Структура базы данных

```text
┌─────────────────────┐
│        User         │
├─────────────────────┤
│ id                  │
│ username            │
│ password            │
│ email               │
└──────────┬──────────┘
           │ 1
           │
           │
           │ *
┌──────────▼──────────┐
│        Task         │
├─────────────────────┤
│ id                  │
│ title               │
│ description         │
│ priority            │
│ status              │
│ dateAdd             │
│ dateEnd             │
│ completed           │
│ user_id             │
└─────────────────────┘
```

---

# 📂 Структура проекта

```text
src
├── controllers
│   ├── AuthController
│   ├── TaskController
│   └── UserController
│
├── entity
│   ├── User
│   └── Task
│
├── repository
│   ├── UserRepository
│   └── TaskRepository
│
├── service
│   ├── UserService
│   └── TaskService
│
├── security
│   └── SecurityConfig
│
├── templates
│   ├── login.html
│   ├── register.html
│   ├── task-form.html
│   └── task-list.html
│
├── static
│   ├── style.css
│   └── style_form.css
│
└── application.properties
```

---

# ⚙ Реализованный функционал

| Возможность | Статус |
|-------------|:------:|
| Регистрация пользователей | ✅ |
| Авторизация | ✅ |
| Spring Security | ✅ |
| BCrypt Password Encoder | ✅ |
| CRUD операций над задачами | ✅ |
| Создание задач | ✅ |
| Редактирование задач | ✅ |
| Удаление задач | ✅ |
| Изменение статуса | ✅ |
| Сортировка задач | ✅ |
| Привязка задач к пользователю | ✅ |
| PostgreSQL | ✅ |
| Responsive UI | ✅ |

---

# 🚀 Запуск проекта

## 1. Клонировать репозиторий

```bash
git clone https://github.com/xderesx1/todolist.git
```

## 2. Перейти в каталог проекта

```bash
cd todolist
```

## 3. Настроить подключение к PostgreSQL

В файле

```properties
src/main/resources/application.properties
```

укажите свои параметры подключения:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tododb
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

## 4. Собрать проект

```bash
mvn clean install
```

---

## 5. Запустить приложение

```bash
mvn spring-boot:run
```

или

```bash
java -jar target/todo-0.0.1-SNAPSHOT.jar
```

После запуска приложение будет доступно по адресу

```
http://localhost:8080
```

---

# 🔒 Безопасность

Проект использует возможности **Spring Security**.

Реализовано:

- регистрация пользователей;
- собственная страница входа;
- BCrypt-хеширование паролей;
- защита всех страниц приложения;
- автоматическое перенаправление после успешной авторизации;
- безопасный выход из системы.

---

# 🎨 Пользовательский интерфейс

Интерфейс приложения разработан с использованием **Bootstrap 5** и собственного CSS.

Особенности оформления:

- современный минималистичный дизайн;
- плавные анимации;
- адаптивная верстка;
- красивые таблицы;
- стилизованные формы;
- поддержка мобильных устройств.

---

# 🚀 Планы по развитию

- 🔍 Поиск задач
- 🏷 Категории
- 🚩 Цветовые приоритеты
- 📅 Календарь
- 🔔 Напоминания
- 🌙 Темная тема
- 📈 Статистика выполнения задач
- 📱 REST API
- 📖 Swagger/OpenAPI
- 🐳 Docker
- ☁ Deploy

---

# 🤝 Вклад в проект

Если вы хотите улучшить проект:

1. Fork репозиторий.
2. Создайте новую ветку.

```bash
git checkout -b feature/new-feature
```

3. Зафиксируйте изменения.

```bash
git commit -m "Add new feature"
```

4. Отправьте изменения.

```bash
git push origin feature/new-feature
```

5. Создайте Pull Request.

---

# 📄 Лицензия

Проект распространяется по лицензии **MIT**.

---

<div align="center">

### ⭐ Если проект оказался полезным — поставьте звезду репозиторию!

Спасибо за внимание!

</div>
