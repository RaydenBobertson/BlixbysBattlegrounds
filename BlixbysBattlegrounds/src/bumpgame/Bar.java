/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bumpgame;
import basicgraphics.BasicFrame;
import basicgraphics.ClockWorker;
import basicgraphics.Sprite;
import basicgraphics.SpriteCollisionEvent;
import basicgraphics.SpriteComponent;
import basicgraphics.Task;
import basicgraphics.images.Picture;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
/**
 *
 * @author brayd
 */
public class Bar extends Sprite {
    public Picture bar;
    public int width;
    public Bar (SpriteComponent sc){
        super(sc);
        width = 80;
        Image im = BasicFrame.createImage(80, 10);
        Graphics g = im.getGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 80, 10);
        setX (350);
        setY (380);
        bar = new Picture (im);
        setPicture (bar);
    }
    public void increasebar(int increase){
        width += increase;
        Image im = BasicFrame.createImage(width, 10);
        Graphics g = im.getGraphics();
        g.setColor(Color.white);
        g.fillRect(0, 0, width, 10);
        bar = new Picture (im);
        setPicture(bar);
    }
    @Override
    public void processEvent(SpriteCollisionEvent se) {
        SpriteComponent sc = getSpriteComponent();
        if (se.xlo) {
            setX(0);
        }
        if (se.xhi) {
            setX(sc.getWidth()-getWidth());
        } 
    }
}