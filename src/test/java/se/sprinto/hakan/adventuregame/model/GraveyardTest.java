package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

public class GraveyardTest {

    private GraveyardRoom graveyardRoom;
    private FakeUI fakeUI;
    private Player player;

    @BeforeEach
    public void setGraveyardRoom(){
        graveyardRoom = new GraveyardRoom();
        fakeUI = new FakeUI();
        player = new Player.Builder()
                .name("Martin")
                .health(100)
                .score(0)
                .strength(10)
                .foundKey(false)
                .defeatedEnemy(false)
                .openedChest(false)
                .foundSword(false)
                .build();
    }
    @Test
    public void testEnterRoom() {
        fakeUI.setInput("a");
        graveyardRoom.enterRoom(player, fakeUI);
        Assertions.assertTrue(player.hasDefeatedEnemy());
    }

}
