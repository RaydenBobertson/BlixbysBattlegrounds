/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marslander;
import basicgraphics.BasicFrame;
import basicgraphics.ClockWorker;
import basicgraphics.Sprite;
import basicgraphics.SpriteCollisionEvent;
import basicgraphics.SpriteComponent;
import basicgraphics.Task;
import basicgraphics.images.Picture;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
/**
 *
 * @author brayd
 */
public class Rocket extends Sprite {
    public Picture rocket;
    public Picture rocketwithflame;
    public Rocket(SpriteComponent sc) {
        super(sc);
        Image im = BasicFrame.createImage(20,30);
        Graphics2D g = (Graphics2D) im.getGraphics();
        int w = im.getWidth(sc);
        int h = im.getHeight(sc);
        g.setColor(Color.blue);
        int xpoints[] = {w/2, w, w, 0, 0};
        int ypoints[] = {0, h/3, 2*h/3, 2*h/3, h/3};
        g.fillPolygon(xpoints,ypoints, 5);
        rocket = new Picture(im);
        setPicture(rocket);
        freezeOrientation = true;
        setX(w/2);
        setY(h/2);
        g.drawLine(0, 2*h/3, 0, h);
        g.drawLine(w-1,2*h/3,w-1,h);
        
        Image image = BasicFrame.createImage(20,30);
        Graphics2D graphics = (Graphics2D) image.getGraphics();
        int x = image.getWidth(sc);
        int y = image.getHeight(sc);
        graphics.setColor(Color.blue);
        int x2points[] = {x/2, x, x, 0, 0};
        int y2points[] = {0, y/3, 2*y/3, 2*y/3, y/3};
        graphics.fillPolygon(x2points,y2points, 5);
        graphics.drawLine(0, 2*h/3, 0, h);
        graphics.drawLine(w-1,2*h/3,w-1,h);
        graphics.setColor(Color.orange);
        rocketwithflame = new Picture(image);
        setPicture(rocketwithflame);
        freezeOrientation = true;
        setX(x/2);
        setY(y/2);
        int fxpoints[] = {x/4, x/2, 3*x/4};
        int fypoints[] = {2*y/3, y, 2*y/3};
        graphics.fillPolygon(fxpoints,fypoints,3);
        
        rocketwithflame = new Picture(image);

        
        Task b;
        Task task = new Task(){
            @Override
           public void run(){
               double vx = getVelX();
               double vy = getVelY();
               
               vy += 0.002;
               
               setVel(vx, vy);
           } 
        };
        
        ClockWorker.addTask(task);
    }   
       
    @Override
    public void processEvent(SpriteCollisionEvent se) {
        SpriteComponent sc = getSpriteComponent();
        if (se.xlo) {
            setX(sc.getSize().width-getWidth());
        }
        if (se.xhi) {
            setX(0);
        }
        if (se.ylo) {
            setY(sc.getSize().height-getHeight());
        }
        if (se.yhi) {
            setY(0);
        }
      }
        
    }
