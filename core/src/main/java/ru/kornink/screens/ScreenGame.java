package ru.kornink.screens;

import static ru.kornink.MyGdxGame.SCR_HEIGHT;
import static ru.kornink.MyGdxGame.SCR_WIDTH;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.kornink.MyGdxGame;
import ru.kornink.characters.Bird;
import ru.kornink.characters.Coin;
import ru.kornink.characters.Tube;
import ru.kornink.components.MovingBackground;
import ru.kornink.components.PointCounter;

public class ScreenGame implements Screen {
    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;
    MyGdxGame myGdxGame;
    Bird bird;
    Coin coin;
    PointCounter pointCounter;
    MovingBackground background;
    int tubeCount = 3;
    Tube[] tubes;
    int gamePoints;
    boolean isGameOver;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("backgrounds/game_bg.png");
        bird = new Bird(20, SCR_HEIGHT / 2, 10, 250, 200);
        coin = new Coin(60, 60);
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
    }

    @Override
    public void show() {
        gamePoints = 0;
        isGameOver = false;
        bird.setY(SCR_HEIGHT / 2);
        if (tubes != null) {
            for (Tube tube : tubes) {
                tube.dispose();
            }
        }
        initTubes();
        coin.resetPosition(tubes[0]);
    }

    @Override
    public void render(float delta) {
        if (isGameOver) {
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
            return;
        }
        if (Gdx.input.justTouched()) {
            bird.onClick();
        }
        background.move();
        bird.fly();
        coin.move(tubes[0]);
        if (coin.isCollected(bird)) {
            gamePoints += 1;
        }
        if (!bird.isInField()) {
            System.out.println("not in field");
            isGameOver = true;
        }
        for (Tube tube : tubes) {
            tube.move();
            if (tube.isHit(bird)) {
                isGameOver = true;
                System.out.println("hit");
            } else if (tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();
                System.out.println(gamePoints);
            }
        }
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        bird.draw(myGdxGame.batch);
        coin.draw(myGdxGame.batch);
        for (Tube tube : tubes) tube.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);
        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        bird.dispose();
        coin.dispose();
        background.dispose();
        pointCounter.dispose();
        if (tubes != null) {
            for (int i = 0; i < tubeCount; i++) {
                tubes[i].dispose();
            }
        }
    }

    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }
}
