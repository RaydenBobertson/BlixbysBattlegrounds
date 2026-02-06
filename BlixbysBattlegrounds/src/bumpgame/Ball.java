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
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author brayd
 */
public class Ball extends Sprite{
    public static List<Ball> balls = new ArrayList<>(); 
    public static int ballnum;
    @Override
    public void setActive(boolean b) {
        if(isActive() == b)
            return;
        if(b){
            ballnum++;
        }
        else{
            ballnum--;
            balls.remove(this);
        }
        super.setActive(b);
    }
    Ball(SpriteComponent sc, String image) {
           super(sc);
           balls.add(this);
           ballnum++;
           Image im = BasicFrame.createImage(20, 20);
           Graphics g = im.getGraphics();
           g.fillOval(0, 0, 20, 20);
           setX (378);
           setY (350);       
           setVel(-1.75,-1.75);
           Picture ball = new Picture (image);
           setPicture (ball);
    }
    
    public void removeball(){
        balls.remove(this);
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