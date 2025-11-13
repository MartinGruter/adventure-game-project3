package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

public class ForestRoomTest {

    @Test
    @DisplayName("Test if player has found key when input is ja")
    public void testEnterRoom(){
        ForestRoom forestRoom = new ForestRoom();

        Player player = new Player.Builder()
                .name("Martin")
                .health(100)
                .score(0)
                .strength(10)
                .foundKey(false)
                .defeatedEnemy(false)
                .openedChest(false)
                .foundSword(false)
                .build();
        FakeUI fakeUI = new FakeUI();
        fakeUI.setInput("ja");
        forestRoom.enterRoom(player, fakeUI);

        Assertions.assertTrue(player.hasFoundKey());

    }
}
