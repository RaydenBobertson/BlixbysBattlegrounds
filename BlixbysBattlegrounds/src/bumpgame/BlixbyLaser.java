/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bumpgame;
import basicgraphics.BasicFrame;
import basicgraphics.CollisionEventType;
import basicgraphics.Sprite;
import basicgraphics.SpriteCollisionEvent;
import basicgraphics.SpriteComponent;
import basicgraphics.images.Picture;
import java.awt.Graphics;
import java.awt.Image;
import static bumpgame.Blixby.blixbyx;
import static bumpgame.Blixby.blixbyy;
/**
 *
 * @author brayd
 */
public class BlixbyLaser extends Sprite{
    private Blixby blixby;
    BlixbyLaser(SpriteComponent sc, Blixby blixby, String image) {
        super(sc);
        this.blixby = blixby;
        Image im = BasicFrame.createImage(20, 20);
        Graphics g = im.getGraphics();
        g.fillOval(0, 0, 20, 20);
        setX (blixbyx);
        setY(blixbyy + 10);
        setVel(0,1.5);
        Picture ball = new Picture (image);
        setPicture (ball);
    }
    public Blixby getBlixby(){
        return blixby;
    }
}