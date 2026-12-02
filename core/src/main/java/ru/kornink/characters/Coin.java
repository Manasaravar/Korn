package ru.kornink.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;

public class Coin {

    int x, y;
    int width, height;
    int speed = 3;
    boolean isCollected;
    Texture texture;
    Random random;

    public Coin(int width, int height) {
        this.width = width;
        this.height = height;
        this.texture = new Texture("coin.png");
        this.random = new Random();
    }

    public void move(Tube tube) {
        x -= speed;
        if (x + width < 0) {
            resetPosition(tube);
        }
    }

    public void resetPosition(Tube tube) {
        x = tube.x + (tube.width - width) / 2;
        int minY = tube.gapY - tube.gapHeight / 2 + 30;
        int maxY = tube.gapY + tube.gapHeight / 2 - height - 30;
        y = minY + random.nextInt(maxY - minY);
        isCollected = false;
    }

    public boolean isCollected(Bird bird) {
        if (!isCollected &&
            bird.x < x + width &&
            bird.x + bird.width > x &&
            bird.y < y + height &&
            bird.y + bird.height > y) {
            isCollected = true;
            return true;
        }
        return false;
    }

    public void draw(Batch batch) {
        if (!isCollected) {
            batch.draw(texture, x, y, width, height);
        }
    }

    public void dispose() {
        texture.dispose();
    }
}
