package com.productstar.step1.block3.practice02.task2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/*
Пример вывода программы:

Добавлен игрок: Alice (ID: 1, Рейтинг: 1500)
Добавлен игрок: Bob (ID: 2, Рейтинг: 1400)
Добавлен игрок: Charlie (ID: 3, Рейтинг: 1550)

Топ 3 игрока:
1. Charlie - 1550
2. Alice - 1500
3. Bob - 1400

Обновлен рейтинг игрока Bob: 1600

Топ 3 игрока после обновления:
1. Bob - 1600
2. Charlie - 1550
3. Alice - 1500

Текущий ранг Alice: 3

Попытка получить ранг несуществующего игрока:
Ошибка: Игрок с ID 4 не найден в системе
*/
public class RankingSystem {

    // Ключ — рейтинг (сортируется по возрастанию), значение — множество игроков с этим рейтингом
    private final TreeMap<Integer, Set<Player>> playerRankings;
    // Быстрый доступ к игроку по ID
    private final Map<Integer, Player> playersById;

    public RankingSystem() {
        this.playerRankings = new TreeMap<>();
        this.playersById = new HashMap<>();
    }

    public void addPlayer(Player player) {
        playersById.put(player.getId(), player);
        // computeIfAbsent создаёт LinkedHashSet, если для рейтинга ещё нет корзины
        playerRankings
                .computeIfAbsent(player.getRating(), k -> new LinkedHashSet<>())
                .add(player);
        System.out.println("Добавлен игрок: " + player);
    }

    public void updatePlayerRating(int playerId, int newRating) throws PlayerNotFoundException {
        Player player = playersById.get(playerId);
        if (player == null) {
            throw new PlayerNotFoundException("Игрок с ID " + playerId + " не найден в системе");
        }

        int oldRating = player.getRating();
        Set<Player> oldBucket = playerRankings.get(oldRating);
        if (oldBucket != null) {
            oldBucket.remove(player);
            // Если в старом рейтинге больше нет игроков — удаляем пустой ключ из TreeMap
            if (oldBucket.isEmpty()) {
                playerRankings.remove(oldRating);
            }
        }

        player.setRating(newRating);
        playerRankings
                .computeIfAbsent(newRating, k -> new LinkedHashSet<>())
                .add(player);

        System.out.println("Обновлен рейтинг игрока " + player.getName() + ": " + newRating);
    }

    public List<Player> getTopPlayers(int n) throws InvalidTopCountException {
        if (n <= 0 || n > playersById.size()) {
            throw new InvalidTopCountException(
                    "Некорректное количество игроков для топа: " + n + " (всего в системе: " + playersById.size() + ")");
        }

        List<Player> top = new ArrayList<>();
        // descendingMap() перебирает рейтинги от максимального к минимальному
        for (Map.Entry<Integer, Set<Player>> entry : playerRankings.descendingMap().entrySet()) {
            List<Player> sortedInBucket = new ArrayList<>(entry.getValue());
            sortedInBucket.sort(Comparator.comparingInt(Player::getId));

            for (Player p : sortedInBucket) {
                top.add(p);
                if (top.size() == n) {
                    return top;
                }
            }
        }
        return top;
    }

    public int getPlayerRank(int playerId) throws PlayerNotFoundException {
        Player target = playersById.get(playerId);
        if (target == null) {
            throw new PlayerNotFoundException("Игрок с ID " + playerId + " не найден в системе");
        }

        int rank = 0;
        for (Map.Entry<Integer, Set<Player>> entry : playerRankings.descendingMap().entrySet()) {
            List<Player> sortedInBucket = new ArrayList<>(entry.getValue());
            sortedInBucket.sort(Comparator.comparingInt(Player::getId));

            for (Player p : sortedInBucket) {
                rank++;
                if (p.equals(target)) {
                    return rank;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        RankingSystem system = new RankingSystem();

        Player alice = new Player(1, "Alice", 1500);
        Player bob = new Player(2, "Bob", 1400);
        Player charlie = new Player(3, "Charlie", 1550);

        system.addPlayer(alice);
        system.addPlayer(bob);
        system.addPlayer(charlie);
        System.out.println();

        try {
            printTop(system, 3);
            System.out.println();

            system.updatePlayerRating(2, 1600);
            System.out.println();

            System.out.println("Топ 3 игрока после обновления:");
            printTop(system, 3);
            System.out.println();

            System.out.println("Текущий ранг Alice: " + system.getPlayerRank(1));
            System.out.println();

            System.out.println("Попытка получить ранг несуществующего игрока:");
            try {
                system.getPlayerRank(4);
            } catch (PlayerNotFoundException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            // Проверка исключения при запросе топа больше, чем всего игроков
            try {
                system.getTopPlayers(10);
            } catch (InvalidTopCountException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

        } catch (PlayerNotFoundException | InvalidTopCountException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printTop(RankingSystem system, int n)
            throws InvalidTopCountException {
        System.out.println("Топ " + n + " игрока:");
        List<Player> top = system.getTopPlayers(n);
        for (int i = 0; i < top.size(); i++) {
            Player p = top.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " - " + p.getRating());
        }
    }
}
