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
public class FailZone extends Sprite {
    public Picture failzone;
    public FailZone (SpriteComponent sc){
        super(sc);
        Image im = BasicFrame.createImage(800, 10);
        Graphics g = im.getGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 5, 800, 4);
        setX (0);
        setY (390);
        failzone = new Picture (im);
        setPicture (failzone);
    }
}