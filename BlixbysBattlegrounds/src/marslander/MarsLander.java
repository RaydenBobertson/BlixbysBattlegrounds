/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marslander;

import basicgraphics.BasicFrame;
import basicgraphics.ClockWorker;
import basicgraphics.SpriteComponent;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;

/**
 *
 * @author brayd
 */
public class MarsLander {
    public static void main(String[] args){
        final BasicFrame bf = new BasicFrame ("Mars Lander");
        final SpriteComponent sc = new SpriteComponent();
        Dimension dimension = new Dimension(800,400);
        sc.setPreferredSize(dimension);
        LandingPad lp = new LandingPad(sc);
        Rocket r = new Rocket(sc);
        bf.createBasicLayout(sc);
        bf.show();
        
        ClockWorker.addTask(sc.moveSprites());
        ClockWorker.initialize(10);
        
        bf.addKeyListener(new KeyAdapter(){
          public void keyPressed(KeyEvent e){
              int keycode = e.getKeyCode();
              
              switch(keycode){
                  case KeyEvent.VK_UP-> {
                     r.setVelY(r.getVelY()-0.04);
                     r.setPicture(r.rocketwithflame);
                  }
                  case KeyEvent.VK_RIGHT-> r.setVel(r.getVelX()+ 0.02, r.getVelY());
                  case KeyEvent.VK_LEFT-> r.setVel(r.getVelX()- 0.02, r.getVelY());

              }
          }
          @Override
          public void keyReleased(KeyEvent e){
              r.setPicture(r.rocket);
          }
        });
        sc.addSpriteSpriteCollisionListener(Rocket.class, LandingPad.class, (Rocket sp1, LandingPad sp2) -> {
          sp1.setActive(false);
          if(sp1.getVelX()>0.1|sp1.getVelX()<-0.1){
              JOptionPane.showMessageDialog(sc, "X-Velocity too large! " + sp1.getVelX());
          }
          else if(sp1.getVelY() > 0.4){
              JOptionPane.showMessageDialog(sc, "Y-Velocity too large! " + sp1.getVelY());
          }
          else{
              JOptionPane.showMessageDialog(sc, "You landed safely! You Win! ");
         }
      
        });
    }
}
