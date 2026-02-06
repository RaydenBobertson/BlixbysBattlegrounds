/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bumpgame;
import basicgraphics.BasicFrame;
import basicgraphics.Sprite;
import basicgraphics.SpriteComponent;
import basicgraphics.images.Picture;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.Rectangle2D;
/**
 *
 * @author brayd
 */
public class ExplosiveBlock extends Sprite {
    static int blocknum;
    public Picture explosiveblock;
    public Rectangle2D.Double blocktop;
    public Rectangle2D.Double blockleft;
    public Rectangle2D.Double blockbottom;
    public Rectangle2D.Double blockright;
    @Override
    public void setActive(boolean b) {
        if(isActive() == b)
            return;
        if(b)
            blocknum++;
        else
            blocknum--;
        super.setActive(b);
    }
    public ExplosiveBlock (SpriteComponent sc, String image){
        super(sc);
        blocknum++;
        Image im = BasicFrame.createImage(20, 20);
        Graphics2D g = (Graphics2D) im.getGraphics();
        blocktop = new Rectangle2D.Double(0, 0, 20, 5);
        blockleft = new Rectangle2D.Double(0, 0, 5, 20);
        blockbottom = new Rectangle2D.Double(0, 15, 20, 5);
        blockright = new Rectangle2D.Double(15, 0, 5, 20);
        explosiveblock = new Picture (image);
        setPicture (explosiveblock);
    }
}