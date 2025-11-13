package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PlayerTest {

    @Test
    public void attackTest(){
        Enemy enemy = new Enemy("Vätte", 20, 0, 5);
        Player player = new Player.Builder()
                .name("Martin")
                .health(100)
                .score(0)
                .strength(10)
                .foundKey(false)
                .defeatedEnemy(false)
                .openedChest(false)
                .build();

        player.attack(enemy);
        Assertions.assertEquals(10, enemy.getHealth());
    }
}
