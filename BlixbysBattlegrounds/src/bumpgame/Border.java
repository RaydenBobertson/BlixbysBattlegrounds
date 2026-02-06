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
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Rectangle2D;
/**
 *
 * @author brayd
 */
public class Border extends Sprite {
    public Picture border;
    public Rectangle2D.Double bordertop;
    public Rectangle2D.Double borderleft;
    public Rectangle2D.Double borderbottom;
    public Rectangle2D.Double borderright;
    public Border (SpriteComponent sc){
        super(sc);
        Image im = BasicFrame.createImage(800, 400);
        Graphics2D g = (Graphics2D) im.getGraphics();
        bordertop = new Rectangle2D.Double(0, 0, 5, 800);
        borderleft = new Rectangle2D.Double(0, 0, 800, 5);
        borderbottom = new Rectangle2D.Double(0, 395, 800, 5);
        borderright = new Rectangle2D.Double(795, 0, 5, 800);
        g.setColor(Color.WHITE);
        g.fill(bordertop);
        g.fill(borderleft);
        g.fill(borderbottom);
        g.fill(borderright);
        border = new Picture (im);
        setPicture (border);
    }
}