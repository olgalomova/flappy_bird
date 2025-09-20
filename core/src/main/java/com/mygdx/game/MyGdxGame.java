package com.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class MyGdxGame extends ApplicationAdapter {
    SpriteBatch batch;
    Background bg;
    Bird bird;
    Obstacles obstacles;
    boolean gameOver;
    Texture restartTexture;
    private Music backgroundMusic;
    private Sound gameOverSound;
    private boolean wasGameOver = false;

    @Override
    public void create () {
        gameOverSound = Gdx.audio.newSound(Gdx.files.internal("C:\\Users\\avomo\\Desktop\\flappy_bird\\assets\\zvuk2_cut.wav"));
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("C:\\Users\\avomo\\Desktop\\flappy_bird\\assets\\zvuk1_normalize.wav"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.5f);
        backgroundMusic.play();
        batch = new SpriteBatch();
        bg = new Background();
        bird = new Bird();
        obstacles = new Obstacles();
        gameOver = false;
        restartTexture = new Texture("reset.png");
    }

    @Override
    public void render () {
        update();
        Gdx.gl.glClearColor(1, 1, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        batch.begin();
        bg.render(batch);
        obstacles.render(batch);
        if(!gameOver) {
            bird.render(batch);
        }else{
            batch.draw(restartTexture, 275, 175);
        }
        batch.end();
    }

    public void update(){
        bg.update();
        bird.update();
        obstacles.update();
        for (int i = 0; i < Obstacles.obs.length; i++) {
            if(bird.position.x > Obstacles.obs[i].position.x && bird.position.x < Obstacles.obs[i].position.x+50){
                if(!Obstacles.obs[i].emptySpace.contains(bird.position)){
                    gameOver = true;
                }
            }
        }
        if(bird.position.y <0 || bird.position.y > 600){
            gameOver = true;
        }
        if (gameOver && !wasGameOver) {
            backgroundMusic.stop();
            gameOverSound.play(0.5f);
            wasGameOver = true;
        }
        if(Gdx.input.isKeyPressed(Input.Keys.SPACE) && gameOver){
            recreate();
        }
    }

    @Override
    public void dispose () {
        batch.dispose();
        backgroundMusic.dispose();
        gameOverSound.dispose();
    }

    public void recreate(){
        gameOverSound.stop();
        bird.recreate();
        obstacles.recreate();
        gameOver = false;
        wasGameOver = false;
        backgroundMusic.play();
    }
}
