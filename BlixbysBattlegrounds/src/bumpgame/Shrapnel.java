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
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author brayd
 */
public class Shrapnel extends Sprite{
    Shrapnel(SpriteComponent sc, String image) {
           super(sc);
           Image im = BasicFrame.createImage(5, 5);
           Graphics g = im.getGraphics();
           g.fillOval(0, 0, 20, 20);
           setVel(-3,-3);
           Picture shrapnel = new Picture (image);
           setPicture (shrapnel);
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