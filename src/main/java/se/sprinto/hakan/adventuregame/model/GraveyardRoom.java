package se.sprinto.hakan.adventuregame.model;

import se.sprinto.hakan.adventuregame.view.UI;

public class GraveyardRoom implements Room{

    @Override
    public void enterRoom(Player player, UI ui) {
        ui.showMessage("Du knallar iväg till en kyrkogård. Ett spöke tittar fram, vad vill du göra?");
        Neutral ghost = new Neutral("Spöke", 40, 0, 10);

        while (player.isAlive() && ghost.isAlive()) {

            String choice = ui.getInput("Vill du (a)ttackera eller bli (v)än med spöket?");
            if (choice.equalsIgnoreCase("a")) {
                player.attack(ghost);
                ui.showMessage("Du attackerar spöket! Spöket HP: " + ghost.getHealth());
                if (ghost.isAlive()) {
                    ghost.attack(player);
                    ui.showMessage("Spöket attackerar dig! Ditt HP: " + player.getHealth());
                } else {
                    ui.showMessage("Du slaktade spöket!");
                    player.setDefeatedEnemy(true);
                }
            } else if (choice.equalsIgnoreCase("v")) {
                ui.showMessage("Spöket ger dig lite poäng.");
                player.addScore(20);
                break;
            }
        }
    }
}
