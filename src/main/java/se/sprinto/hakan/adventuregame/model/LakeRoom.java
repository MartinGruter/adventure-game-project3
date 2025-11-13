package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class LakeRoom implements Room{
    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du ser ett svärd längst ner i sjön.");
        String choice = ui.getInput("Vill du dyka ner i sjön och hämta svärdet? (ja/nej)");
        if (choice.equalsIgnoreCase("ja")) {
            if (!player.hasFoundSword()) {
                ui.showMessage("Du har fått ett svärd och har blivit starkare!");
                player.setStrength(player.getStrength() + 10);
                player.addScore(30);
                player.setFoundSword(true);
            }
            else {
                System.out.println("Du har redan tagit svärdet...");
            }
        }
        else {
            ui.showMessage("Du ignorerar svärdet och går vidare.");
        }
    }
}
