package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class DiningRoom implements Room{
    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du ser en butler som lagat en fet måltid.");
        Friend butler = new Friend("Butler", 20, 0, 30);
        String choice = ui.getInput("Vill du äta tillsammans? (ja/nej)");
        if (choice.equalsIgnoreCase("ja")) {
            ui.showMessage("Du är mätt och belåten!");
            player.addScore(20);
        }

        else if (choice.equalsIgnoreCase("nej")){
            ui.showMessage("Butlern blir helt vild...");
            while (player.isAlive() && butler.isAlive()) {
                String choice2 = ui.getInput("(f)örsvara dig eller (s)pring?");
                if (choice2.equalsIgnoreCase("f")) {
                    butler.attack(player);
                    ui.showMessage("En arg butler attackerar dig! Ditt HP: " + player.getHealth());
                    player.attack(butler);
                    ui.showMessage("Du attackerar tillbaka butlern! Butlerns HP: " + butler.getHealth());

                    if (!butler.isAlive()) {
                        ui.showMessage("Du besegrade butlern!");
                        player.setDefeatedEnemy(true);
                    }
                } else if (choice2.equalsIgnoreCase("s")) {
                    ui.showMessage("Du springer för ditt liv.");
                    break;
                }
            }
        }
    }
}
