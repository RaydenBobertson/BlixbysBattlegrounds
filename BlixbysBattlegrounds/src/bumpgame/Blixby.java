/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bumpgame;
import basicgraphics.BasicFrame;
import basicgraphics.ClockWorker;
import basicgraphics.CollisionEventType;
import basicgraphics.Sprite;
import basicgraphics.SpriteCollisionEvent;
import basicgraphics.SpriteComponent;
import basicgraphics.Task;
import basicgraphics.TaskRunner;
import basicgraphics.images.Picture;
import java.awt.Image;
import java.util.Iterator;

/**
 *
 * @author brayd
 */
public class Blixby extends Sprite {
    private BlixbyLaser laser;
    private HealthBar health;
    public Picture blixby;
    public static double blixbyx;
    public static double blixbyy;
    long startTime = System.currentTimeMillis();
    public static boolean blixbyout = false;
    public boolean damaged = false;
    @Override
    public void setActive(boolean b) {
        if(isActive() == b)
            return;
        if(b){
            blixbyout = true;
        }
        else{
            blixbyout = false;
            super.setActive(b);
        }
    }
    public Blixby(SpriteComponent sc, String image){
        super(sc);
        Picture blixby = new Picture (image);
        setPicture (blixby);
        setY(10);
        setVel(1,0);
        blixbyx = blixby.getX();
        blixbyy = blixby.getY();
        this.laser = new BlixbyLaser(sc, this, "laser.png");
        this.health = new HealthBar(sc, this);
    }
    public BlixbyLaser getLaser() {
        return laser;
    }
    public HealthBar getHealthBar() {
        return health;
    }
    public void removeLaser() {
        laser.setActive(false);
    }
    public void removeHealthBar() {
        health.setActive(false);
    }
    public void DamagedBlixby(String damagedimage){
        setPicture(new Picture ("DamageBlixby.png"));
    }
    public void damageBlixby(int milliseconds, String damagedimage) {
        if (!damaged) {
            damaged = true;
            setPicture(new Picture ("DamageBlixby.png"));
            Blixby currentblixby = this;
            ClockWorker.addTask(new Task() {
                private long startTime = System.currentTimeMillis();
                @Override
                public void run() {
                    if(currentblixby.damaged){
                        if (System.currentTimeMillis() - startTime >= milliseconds) {
                            currentblixby.backtoBlixby();
                            damaged = false;
                        }
                    }
                }
            });
        }
    }
    public void backtoBlixby(){
        setPicture(new Picture ("Blixby.png"));
    }
    @Override
    public void processEvent(SpriteCollisionEvent ce) {
        if (ce.eventType == CollisionEventType.WALL) {
            if (ce.xlo) {
                setVel(Math.abs(getVelX()), getVelY());
            }
            if (ce.xhi) {
                setVel(-Math.abs(getVelX()), getVelY());
            }
            if (ce.ylo) {
                setVel(getVelX(), Math.abs(getVelY()));
            }
            if (ce.yhi) {
                setVel(getVelX(), -Math.abs(getVelY()));
            }
        }
    }
}