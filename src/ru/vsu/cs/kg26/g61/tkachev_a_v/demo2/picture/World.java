package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class World {
    private static final int HORIZON = 360;
    private static final int MAX_WIDTH = 2500;

    private final List<Drawable> sceneObjects = new ArrayList<>();

    private Sky sky;
    private Ground ground;
    private Clouds clouds;
    private Trees trees;
    private House house;
    private Truck truck;
    private RoofOnTruck roof;
    private TextLabel caption;

    private int truckX = 130;
    private int truckBaseY;
    private static final int TRUCK_SPEED = 15;

    public World() {
        initWorld();
    }

    private void initWorld() {
        sky = new Sky(HORIZON);
        ground = new Ground(HORIZON);
        clouds = new Clouds(MAX_WIDTH);
        trees = new Trees(HORIZON, MAX_WIDTH);
        house = new House(HORIZON + 110);

        truckBaseY = HORIZON + 175;
        truck = new Truck(truckX, truckBaseY);
        roof = new RoofOnTruck(truck);

        caption = new TextLabel("Дом остался, крыша уехала",
                truck.getCargoCenterX(), truck.getCargoCenterY());


        sceneObjects.add(truck);
        sceneObjects.add(roof);
        sceneObjects.add(caption);
    }

    public void update() {
        truckX -= TRUCK_SPEED;
        if (truckX < -600) {
            truckX = MAX_WIDTH;
        }
        truck.setPosition(truckX, truckBaseY);
        caption.setPosition(truck.getCargoCenterX(), truck.getCargoCenterY());
    }

    public void draw(Graphics2D g, int currentWidth, int currentHeight) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        sky.draw(g, currentWidth, currentHeight);
        clouds.draw(g, currentWidth);
        ground.draw(g, currentWidth, currentHeight);
        trees.draw(g, currentWidth);
        house.draw(g);

        for (Drawable d : sceneObjects) {
            d.draw(g);
        }
    }
}