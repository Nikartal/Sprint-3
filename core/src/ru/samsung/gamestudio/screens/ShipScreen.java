package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.GameResources;
import ru.samsung.gamestudio.GameSettings;
import ru.samsung.gamestudio.managers.MemoryManager;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.ButtonView;
import ru.samsung.gamestudio.components.ImageView;
import ru.samsung.gamestudio.components.MovingBackgroundView;
import ru.samsung.gamestudio.components.TextView;

import java.util.ArrayList;

public class ShipScreen extends ScreenAdapter {

    MyGdxGame myGdxGame;

    MovingBackgroundView backgroundView;
    TextView titleTextView;
    ImageView blackoutImageView;
    ButtonView returnButton;
    TextView superShoot;
    TextView superLive;
    TextView superSpeed;

    public ShipScreen(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);
        titleTextView = new TextView(myGdxGame.largeWhiteFont, 256, 956, "Ship Parameters");
        blackoutImageView = new ImageView(85, 365, GameResources.BLACKOUT_MIDDLE_IMG_PATH);

        superShoot = new TextView(
                myGdxGame.commonWhiteFont,
                173, 717,
                "Super Shoot: " + translateStateToText(MemoryManager.loadIsSuperShoot())
        );

        superSpeed = new TextView(
                myGdxGame.commonWhiteFont,
                173, 658,
                "Super Speed: " + translateStateToText(MemoryManager.loadIsSuperSpeed())
        );

        superLive = new TextView(
                myGdxGame.commonWhiteFont,
                173, 599,
                "Super Trash: " + translateStateToText(MemoryManager.loadIsSuperLive())
        );

        returnButton = new ButtonView(
                280, 447,
                160, 70,
                myGdxGame.commonBlackFont,
                GameResources.BUTTON_SHORT_BG_IMG_PATH,
                "return"
        );

    }

    @Override
    public void render(float delta) {

        handleInput();

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        myGdxGame.batch.begin();

        backgroundView.draw(myGdxGame.batch);
        titleTextView.draw(myGdxGame.batch);
        blackoutImageView.draw(myGdxGame.batch);
        returnButton.draw(myGdxGame.batch);
        superShoot.draw(myGdxGame.batch);
        superLive.draw(myGdxGame.batch);
        superSpeed.draw(myGdxGame.batch);

        myGdxGame.batch.end();
    }

    void handleInput() {
        if (Gdx.input.justTouched()) {
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (returnButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                myGdxGame.setScreen(myGdxGame.menuScreen);
            }
            if (superSpeed.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                MemoryManager.saveSuperSpeed(!MemoryManager.loadIsSuperSpeed());
                superSpeed.setText("Super Speed: " + translateStateToText(MemoryManager.loadIsSuperSpeed()));
                if (MemoryManager.loadIsSuperSpeed()) {
                    GameSettings.SHIP_FORCE_RATIO = 100;}
                else GameSettings.SHIP_FORCE_RATIO = 10;
            }
            if (superShoot.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                MemoryManager.saveSuperShoot(!MemoryManager.loadIsSuperShoot());
                superShoot.setText("Super Shoot: " + translateStateToText(MemoryManager.loadIsSuperShoot()));
                if (MemoryManager.loadIsSuperShoot()) {
                    GameSettings.SHOOTING_COOL_DOWN = 100;}
                else GameSettings.SHOOTING_COOL_DOWN = 1000;
            }
            if (superLive.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                MemoryManager.saveSuperLive(!MemoryManager.loadIsSuperLive());
                superLive.setText("Super Trash: " + translateStateToText(MemoryManager.loadIsSuperLive()));
                if (MemoryManager.loadIsSuperShoot()) {
                    GameSettings.STARTING_TRASH_APPEARANCE_COOL_DOWN = 200;}
                else GameSettings.STARTING_TRASH_APPEARANCE_COOL_DOWN = 2000;
            }
        }
    }

    private String translateStateToText(boolean state) {
        return state ? "ON" : "OFF";
    }
}
