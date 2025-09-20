package com.mygdx.game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Background {
    class BgPicture {
        private Texture tx;
        private Vector2 pos;

        public BgPicture(Vector2 pos) {
            tx = new Texture("sky.png");
            this.pos = pos;
        }

    }
    private int speed;
    private BgPicture[] bgps;

    public Background() {
        speed = 4;
        bgps = new BgPicture[2];
        bgps[0] = new BgPicture(new Vector2(0, 0));
        bgps[1] = new BgPicture(new Vector2(800, 0));
    }
    public void render(SpriteBatch batch) {
        for (int i = 0; i < bgps.length; i++) {
            batch.draw(bgps[i].tx, bgps[i].pos.x, bgps[i].pos.y);
        }
    }
    public void update() {
        for (int i = 0; i < bgps.length; i++) {
            bgps[i].pos.x -= speed;
        }
        if (bgps[0].pos.x < -800) {
            bgps[0].pos.x = 0;
            bgps[1].pos.x = 800;
        }
    }
}
