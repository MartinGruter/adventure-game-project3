package se.sprinto.hakan.adventuregame.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.sprinto.hakan.adventuregame.view.FakeUI;

public class LakeRoomTest {

    private LakeRoom lakeRoom;
    private FakeUI fakeUI;
    private Player player;

    @BeforeEach
    public void setLakeRoom(){
        lakeRoom = new LakeRoom();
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
        FakeUI fakeUI = new FakeUI();
        fakeUI.setInput("ja");
        lakeRoom.enterRoom(player, fakeUI);
        Assertions.assertTrue(player.hasFoundSword());
    }
}
