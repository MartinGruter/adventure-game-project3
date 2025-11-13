package se.sprinto.hakan.adventuregame.model;

public class Player extends AbstractCharacter {
    private boolean foundKey;
    private boolean defeatedEnemy;
    private boolean openedChest;
    private boolean foundSword;


    private Player(Builder builder) {
        super(builder.name, builder.health, builder.score, builder.strength);

    }

    public static class Builder {
        private String name;
        private int health;
        private int score;
        private int strength;
        private boolean foundKey;
        private boolean defeatedEnemy;
        private boolean openedChest;
        private boolean foundSword;

        public Builder name(String name){
            this.name = name;
            return this;
        }
        public Builder health(int health){
            this.health = health;
            return this;
        }
        public Builder score(int score){
            this.score = score;
            return this;
        }

        public Builder strength(int strength){
            this.strength = strength;
            return this;
        }

        public Builder defeatedEnemy(boolean defeatedEnemy){
            this.defeatedEnemy = defeatedEnemy;
            return this;
        }

        public Builder foundKey(boolean foundKey){
            this.foundKey = foundKey;
            return this;
        }

        public Builder openedChest(boolean openedChest){
            this.openedChest = openedChest;
            return this;
        }

        public Builder foundSword(boolean foundSword){
            this.foundSword = foundSword;
            return this;
        }


        public Player build(){
            return new Player(this);
        }
    }













    public boolean hasFoundKey() {
        return foundKey;
    }

    public void setFoundKey(boolean foundKey) {
        this.foundKey = foundKey;
    }

    public boolean hasDefeatedEnemy() {
        return defeatedEnemy;
    }


    public void setDefeatedEnemy(boolean defeatedEnemy) {
        this.defeatedEnemy = defeatedEnemy;
    }

    public boolean hasOpenedChest() {
        return openedChest;
    }

    public void setOpenedChest(boolean openedChest) {
        this.openedChest = openedChest;
    }

    public boolean hasFoundSword(){
        return foundSword;
    }

    public void setFoundSword(boolean foundSword){
        this.foundSword = foundSword;
    }

    public boolean hasWon() {
        return foundKey && defeatedEnemy && openedChest;
    }

    @Override
    public void attack(AbstractCharacter target) {
        target.setHealth(target.getHealth() - this.getStrength());

        if (!target.isAlive()) {
            addScore(50);
        }
    }
}
