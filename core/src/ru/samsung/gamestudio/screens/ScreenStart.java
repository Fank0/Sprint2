package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenStart implements Screen {

    MyGdxGame myGdxGame;
    MovingBackground background;
    TextButton buttonEasy;
    TextButton buttonNormal;
    TextButton buttonHard;
    PointCounter title;
    PointCounter bestScore;
    PointCounter difficulty;

    public ScreenStart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("backgrounds/restart_bg.png");
        buttonEasy = new TextButton(100, 220, "Easy", 300, 110);
        buttonNormal = new TextButton(490, 220, "Normal", 300, 110);
        buttonHard = new TextButton(880, 220, "Hard", 300, 110);
        title = new PointCounter(440, 650);
        bestScore = new PointCounter(440, 540);
        difficulty = new PointCounter(400, 420);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonEasy.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.birdSpeed = 7;
                myGdxGame.levelSpeed = 0.7f;
                myGdxGame.setScreen(myGdxGame.screenGame);
                return;
            }
            if (buttonNormal.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.birdSpeed = 10;
                myGdxGame.levelSpeed = 1f;
                myGdxGame.setScreen(myGdxGame.screenGame);
                return;
            }
            if (buttonHard.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.birdSpeed = 13;
                myGdxGame.levelSpeed = 1.3f;
                myGdxGame.setScreen(myGdxGame.screenGame);
                return;
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        title.drawText(myGdxGame.batch, "FlappyBird");
        bestScore.drawText(myGdxGame.batch, "Best score: " + myGdxGame.getBestScore());
        difficulty.drawText(myGdxGame.batch, "Choose difficulty");
        buttonEasy.draw(myGdxGame.batch);
        buttonNormal.draw(myGdxGame.batch);
        buttonHard.draw(myGdxGame.batch);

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
        background.dispose();
        buttonEasy.dispose();
        buttonNormal.dispose();
        buttonHard.dispose();
        title.dispose();
        bestScore.dispose();
        difficulty.dispose();
    }
}
