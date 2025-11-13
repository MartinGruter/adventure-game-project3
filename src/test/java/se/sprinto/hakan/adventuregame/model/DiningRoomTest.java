package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

public class DiningRoomTest {

    private DiningRoom diningRoom;
    private FakeUI fakeUI;
    private Player player;
    private Friend friend;

    @BeforeEach
    public void setDiningRoom(){
        diningRoom = new DiningRoom();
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
        friend = new Friend("Butler", 20, 0, 30);
    }
    @Test
    public void testEnterRoom() {
        fakeUI.setInput("f");
        diningRoom.enterRoom(player, fakeUI);
        int result = player.getHealth() - friend.getStrength();
        Assertions.assertEquals(70, result);
    }
}
