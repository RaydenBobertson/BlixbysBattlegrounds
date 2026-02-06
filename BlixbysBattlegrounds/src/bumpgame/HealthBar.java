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
public class HealthBar extends Sprite {
    public Picture health;
    public int width;
    private Blixby blixby;
    public HealthBar (SpriteComponent sc, Blixby blixby){
        super(sc);
        width = 80;
        Image im = BasicFrame.createImage(80, 10);
        Graphics g = im.getGraphics();
        g.setColor(Color.RED);
        g.fillRect(0, 0, 80, 10);
        setX (350);
        setY (10);
        g.setColor(Color.WHITE);
        g.drawString("Blixby", 23, 10);
        health = new Picture (im);
        setPicture (health);
    }
    public void increasebar(int increase){
        width += increase;
        Image im = BasicFrame.createImage(width, 10);
        Graphics g = im.getGraphics();
        g.setColor(Color.RED);
        g.fillRect(0, 0, width, 10);
        g.setColor(Color.WHITE);
        g.drawString("Blixby", 23, 10);
        health = new Picture (im);
        setPicture(health);
    }
    public Blixby getBlixby(){
        return blixby;
    }
}