/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marslander;

import basicgraphics.BasicFrame;
import basicgraphics.Sprite;
import basicgraphics.SpriteComponent;
import basicgraphics.images.Picture;
import java.awt.Graphics;
import java.awt.Image;

/**
 *
 * @author brayd
 */
public class LandingPad extends Sprite {
    public Picture landingpad;
    
    public LandingPad(SpriteComponent sc) {
        super(sc);
        Image im = BasicFrame.createImage(100, 20);
        Graphics g = im.getGraphics();
        g.setColor(java.awt.Color.orange);
        g.fillRect(0, 0, 100, 20);
        setX(350);
        setY(380);
        landingpad = new Picture(im);
        setPicture(landingpad);
    }
    
}
