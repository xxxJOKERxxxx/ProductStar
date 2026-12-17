# Архитектура Практической работы № 2 (Java Core. Коллекции)

## Задача 1. Коворкинг (`task1`)
- **Интерфейс `BookingOperations`**: задаёт контракт бронирования и отмены (`bookWorkspace`, `cancelBooking`), реализует полиморфизм.
- **Класс `Workspace`**: реализует `Comparable<Workspace>` для сортировки по номеру места внутри `TreeSet`. Хранит номер, тип и статус доступности.
- **Класс `User`**: реализует `Comparable<User>` для сортировки по фамилии, затем по имени. Хранит `UUID`, имя, фамилию и собственный `TreeSet<Workspace>` забронированных мест.
- **Класс `CoworkingSystem`**: содержит `TreeSet<Workspace>` всех мест и `TreeMap<User, TreeSet<Workspace>>` для учёта бронирований. Реализует интерфейс `BookingOperations`.
- **Исключения**: `WorkspaceNotAvailableException` и `UserNotRegisteredException` — проверяемые исключения для обработки ошибок бронирования.

## Задача 2. Киберспортивная лига (`task2`)
- **Класс `Player`**: хранит `id`, `name`, `rating`. Переопределены `equals()` и `hashCode()` по `id` для корректного хранения в `Set`.
- **Класс `RankingSystem`**: использует `TreeMap<Integer, Set<Player>>` (рейтинг -> множество игроков) и вспомогательный `HashMap<Integer, Player>` для быстрого поиска по ID. Сортировка по убыванию рейтинга выполняется через `descendingMap()`.
- **Исключения**: `PlayerNotFoundException` и `InvalidTopCountException` для обработки некорректных запросов.