/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bumpgame;
import basicgraphics.BasicFrame;
import basicgraphics.Sprite;
import basicgraphics.SpriteComponent;
import basicgraphics.images.Picture;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;

/**
 *
 * @author brayd
 */
public class BallPowerup extends Sprite{
    public Picture powerup;
    static int powerupnum;   
    public void setActive(boolean b) {
        if(isActive() == b)
            return;
        if(b)
            powerupnum++;
        else
            powerupnum--;
        super.setActive(b);
    }
    public BallPowerup (SpriteComponent sc){
        super(sc);
        powerupnum++;
        Image im = BasicFrame.createImage(20, 20);
        Graphics g = im.getGraphics();
        g.setColor(Color.darkGray);
        g.fillRect(0, 0, 20, 20);
        g.setColor(Color.lightGray);
        g.fillOval(10, 0, 10, 10);
        g.fillOval(0, 4, 10, 10);
        g.fillOval(10, 10, 10, 10);
        powerup = new Picture (im);
        setPicture (powerup);
        setVel(0,1);
    }       
}