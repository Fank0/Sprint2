package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenPause;
import ru.samsung.gamestudio.screens.ScreenRestart;
import ru.samsung.gamestudio.screens.ScreenStart;

public class MyGdxGame extends Game {

    public SpriteBatch batch;
    public OrthographicCamera camera;

    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;

    public ScreenGame screenGame;
    public ScreenRestart screenRestart;
    public ScreenStart screenStart;
    public ScreenPause screenPause;

    public int birdSpeed = 10;
    public float levelSpeed = 1f;
    Preferences preferences;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        screenGame = new ScreenGame(this);
        screenRestart = new ScreenRestart(this);
        screenStart = new ScreenStart(this);
        screenPause = new ScreenPause(this);
        preferences = Gdx.app.getPreferences("FlappyBird");
        setScreen(screenStart);
    }

    public int getBestScore() {
        return preferences.getInteger("bestScore", 0);
    }

    public void updateBestScore(int score) {
        if (score > getBestScore()) {
            preferences.putInteger("bestScore", score);
            preferences.flush();
        }
    }

    @Override
    public void dispose() {
        screenGame.dispose();
        screenRestart.dispose();
        screenStart.dispose();
        screenPause.dispose();
        batch.dispose();
    }
}
