/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bumpgame;
import basicgraphics.BasicContainer;
import basicgraphics.BasicFrame;
import basicgraphics.ClockWorker;
import basicgraphics.Sprite;
import basicgraphics.SpriteComponent;
import basicgraphics.SpriteSpriteCollisionListener;
import basicgraphics.Task;
import basicgraphics.examples.BasicGraphics;
import static basicgraphics.examples.BasicGraphics.DIE_AFTER;
import basicgraphics.images.Picture;
import basicgraphics.sounds.ReusableClip;
import static bumpgame.Ball.ballnum;
import static bumpgame.Block.blocknum;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
/**
 *
 * @author brayd
 */
public class Game {
    public static int level = 1;
    public static int points = 0;
    public static int damage = 0;
    public static List<Ball> balls = new ArrayList<>();
    public static void nextlevel(SpriteComponent sc){
        for (Ball ball: balls){
            ball.setActive(false);
        }
        balls.clear();
        Random rand = new Random();     
        if (level % 3 == 0){
            Blixby blixby = new Blixby(sc, "Blixby.png");
            BlixbyLaser laser = blixby.getLaser();
            HealthBar health = blixby.getHealthBar();   
            sc.addSpriteSpriteCollisionListener(Blixby.class, Ball.class, new SpriteSpriteCollisionListener<Blixby, Ball>() {
                @Override
                public void collision(bumpgame.Blixby sp2, bumpgame.Ball sp1) {
                    damage++;
                    double ballCenterX = sp1.getX() + sp1.getWidth() / 2;
                    double ballCenterY = sp1.getY() + sp1.getHeight() / 2;
                    double vx = sp1.getVelX();
                    double vy = sp1.getVelY();
                    double BlixbyCenterX = sp2.getX() + sp2.getWidth() / 2;
                    double BlixbyCenterY = sp2.getY() + sp2.getHeight() / 2;
                    double dx = Math.abs(ballCenterX - BlixbyCenterX);
                    double dy = Math.abs(ballCenterY - BlixbyCenterY);
                    double sumHalfWidth = (sp1.getWidth() + sp2.getWidth()) / 2;
                    double sumHalfHeight = (sp1.getHeight() + sp2.getHeight()) / 2;
                    if (dx < sumHalfWidth && dy < sumHalfHeight) {
                        double overlapX = sumHalfWidth - dx;
                        double overlapY = sumHalfHeight - dy;
                            if (overlapX > overlapY) {
                                sp1.setVel(vx, -vy);
                            } else {
                                sp1.setVel(-vx, vy);
                            }
                        }
                    blixby.damageBlixby(200, "DamageBlixby.png");
                    sp2.getHealthBar().increasebar(-12);
                    if (damage % 6 == 0){
                        sp2.removeHealthBar();
                        sp2.removeLaser();
                        sp2.setActive(false);
                        points += 250;
                        nextlevel(sc);
                    }
                }
            });
            sc.addSpriteSpriteCollisionListener(Blixby.class, Shrapnel.class, new SpriteSpriteCollisionListener<Blixby, Shrapnel>() {
                @Override
                public void collision(bumpgame.Blixby sp2, bumpgame.Shrapnel sp1) {
                    damage++;
                    sp1.setActive(false);
                    blixby.damageBlixby(200, "DamageBlixby.png");
                    sp2.getHealthBar().increasebar(-12);
                    if (damage % 6 == 0){
                        sp2.removeHealthBar();
                        sp2.removeLaser();
                        sp2.setActive(false);
                        points += 250;
                        nextlevel(sc);
                    }
                }
            });
            sc.addSpriteSpriteCollisionListener(bumpgame.BlixbyLaser.class,bumpgame.FailZone.class,new SpriteSpriteCollisionListener<bumpgame.BlixbyLaser,bumpgame.FailZone>() {
                @Override
                public void collision(bumpgame.BlixbyLaser sp1, bumpgame.FailZone sp2) {
                    sp1.setX(blixby.getX());
                    sp1.setY(blixby.getY());
                }
            });     
        }
        ++level;
    }
    public static void score(Graphics g){
        g.setColor(Color.white);
        g.drawString("Score: " + points, 10, 20);
    }
    public static void levelcount(Graphics g){
        g.setColor(Color.white);
        g.drawString("Level: " + level, 740, 20);
    }
    private void spawnAsteroid(SpriteComponent sc, Dimension dimension) {
        Random random = new Random();
        int rand = random.nextInt(101);
        if (rand > 65) {
            ExplosiveBlock explosiveblock = new ExplosiveBlock(sc, "Asteroid.png");
            explosiveblock.setX(random.nextInt(dimension.width));
            explosiveblock.setY(random.nextInt(dimension.height - 90));
        }
    }
    public static void main(String[] args){
        final BasicFrame bf = new BasicFrame ("Blixby's Battlegrounds");
        
        final Container content = bf.getContentPane();
        final CardLayout cards = new CardLayout();
        content.setLayout(cards);
        BasicContainer bc1 = new BasicContainer();
        content.add(bc1,"Menu");
        final BasicContainer bc2 = new BasicContainer();
        content.add(bc2,"Game");
        Dimension dimension = new Dimension(800,400);
        final SpriteComponent sc = new SpriteComponent(){
            @Override
            public void paintBackground(Graphics g) {
                Dimension d = getSize();
                g.setColor(Color.black);
                g.fillRect(0, 0, d.width, d.height);
                score(g);
                levelcount(g);
                final int stars = 30;
                Random rand = new Random();
                rand.setSeed(0);
                g.setColor(Color.white);
                for(int i=0;i<stars;i++) {
                    int diameter = rand.nextInt(5)+1;
                    int xpos = rand.nextInt(d.width);
                    int ypos = rand.nextInt(d.height);
                    g.fillOval(xpos, ypos, diameter, diameter);
                }
            }
        };
        sc.setPreferredSize(dimension);
        String[][] layout1 = {{
            "Button"
        }};
        bc1.setStringLayout(layout1);
        Picture background = new Picture ("Blixby'sBattlegrounds.png");
        Image im = background.getImage();
        ImageIcon backgroundicon = new ImageIcon(im);
        JButton jstart = new JButton("Start");
        jstart.setIcon(backgroundicon);
        jstart.setContentAreaFilled(false);
        jstart.setBorderPainted(false);
        jstart.setPreferredSize(dimension);
        ReusableClip MainGameTheme = new ReusableClip("MainGameTheme.wav");
        ReusableClip TitleScreenMusic = new ReusableClip("TitleScreenMusic.wav");
        jstart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cards.show(content,"Game");
                bc2.requestFocus();       
                ClockWorker.addTask(sc.moveSprites());
                ClockWorker.initialize(15);
                MainGameTheme.loop();
            }
        });
        bc1.add("Button", jstart);
        String[][] layout = {{
            "BlockBreaker"
        }};
        bc2.setStringLayout(layout);
        bc2.add("BlockBreaker",sc);
        bf.show();
        Bar bar = new Bar(sc);
        bar.setPicture(bar.bar);
        FailZone failzone = new FailZone (sc);
        Ball ball = new Ball(sc, "ball.png");
        Border border = new Border(sc);
        Random rand = new Random();     
        TitleScreenMusic.play();
        bc2.addKeyListener(new KeyAdapter(){
          public void keyPressed(KeyEvent e){
              int keycode = e.getKeyCode();
              switch(keycode){
                  case KeyEvent.VK_RIGHT-> bar.setX(bar.getX() + 20);
                  case KeyEvent.VK_LEFT-> bar.setX(bar.getX() - 20);
              }
          }
        });  
        sc.addSpriteSpriteCollisionListener(bumpgame.Ball.class,bumpgame.Ball.class,new SpriteSpriteCollisionListener<bumpgame.Ball,bumpgame.Ball>() {
            @Override
            public void collision(bumpgame.Ball sp1, bumpgame.Ball sp2) {
                double vx = sp1.getVelX();
                double vy = sp1.getVelY();
                sp1.setVel(sp2.getVelX(), sp2.getVelY());
                sp2.setVel(vx, vy);
            }
        });
        sc.addSpriteSpriteCollisionListener(bumpgame.Block.class,bumpgame.Block.class,new SpriteSpriteCollisionListener<bumpgame.Block,bumpgame.Block>() {
            @Override
            public void collision(bumpgame.Block sp1, bumpgame.Block sp2) {
            sp1.setX(rand.nextInt(dimension.width - 90));
            sp1.setY(rand.nextInt(dimension.height - 90));
            sp2.setX(rand.nextInt(dimension.width - 90));
            sp2.setY(rand.nextInt(dimension.height - 90));
            }
        });      
        sc.addSpriteSpriteCollisionListener(bumpgame.ExplosiveBlock.class,bumpgame.Block.class,new SpriteSpriteCollisionListener<bumpgame.ExplosiveBlock,bumpgame.Block>() {
            @Override
            public void collision(bumpgame.ExplosiveBlock sp1, bumpgame.Block sp2) {
            sp1.setX(rand.nextInt(dimension.width - 90));
            sp1.setY(rand.nextInt(dimension.height - 90));
            sp2.setX(rand.nextInt(dimension.width - 90));
            sp2.setY(rand.nextInt(dimension.height - 90));
            }
        });   
        sc.addSpriteSpriteCollisionListener(bumpgame.ExplosiveBlock.class,bumpgame.ExplosiveBlock.class,new SpriteSpriteCollisionListener<bumpgame.ExplosiveBlock,bumpgame.ExplosiveBlock>() {
            @Override
            public void collision(bumpgame.ExplosiveBlock sp1, bumpgame.ExplosiveBlock sp2) {
            sp1.setX(rand.nextInt(dimension.width - 90));
            sp1.setY(rand.nextInt(dimension.height - 90));
            sp2.setX(rand.nextInt(dimension.width - 90));
            sp2.setY(rand.nextInt(dimension.height - 90));
            }
        });   
        sc.addSpriteSpriteCollisionListener(bumpgame.Block.class,bumpgame.Border.class,new SpriteSpriteCollisionListener<bumpgame.Block,bumpgame.Border>() {
            @Override
            public void collision(bumpgame.Block sp1, bumpgame.Border sp2) {
            sp1.setX(rand.nextInt(dimension.width - 90));
            sp1.setY(rand.nextInt(dimension.height - 90));
            }
        });      
        sc.addSpriteSpriteCollisionListener(bumpgame.ExplosiveBlock.class,bumpgame.Border.class,new SpriteSpriteCollisionListener<bumpgame.ExplosiveBlock,bumpgame.Border>() {
            @Override
            public void collision(bumpgame.ExplosiveBlock sp1, bumpgame.Border sp2) {
            sp1.setX(rand.nextInt(dimension.width - 90));
            sp1.setY(rand.nextInt(dimension.height - 90));
            }
        });  
        sc.addSpriteSpriteCollisionListener(bumpgame.Ball.class,bumpgame.FailZone.class,new SpriteSpriteCollisionListener<bumpgame.Ball,bumpgame.FailZone>() {
            @Override
            public void collision(bumpgame.Ball sp1, bumpgame.FailZone sp2) {
                sp1.setActive(false);
                if (ballnum == 0) {
                    JOptionPane.showMessageDialog(sc, "You Lose, Try Again?\n Score: " +points);
                    System.exit(0);
                }
            }
        });   
        sc.addSpriteSpriteCollisionListener(bumpgame.BlixbyLaser.class,bumpgame.Bar.class,new SpriteSpriteCollisionListener<bumpgame.BlixbyLaser,bumpgame.Bar>() {
            @Override
            public void collision(bumpgame.BlixbyLaser sp1, bumpgame.Bar sp2) {
                if (sp2.width - 20 > 0){
                    sp2.increasebar(-40);
                }
                else {
                    sp2.width = 1;
                    JOptionPane.showMessageDialog(sc, "Your Bar Was Shrunken, Try Again?\n Score: " +points);
                    System.exit(0);
                }
            }
        }); 
        for (int i = 0; i < 30; i++) {
            bumpgame.Block sblock = new bumpgame.Block(sc, "UFO.png");
            sblock.setX(rand.nextInt(dimension.width));
            sblock.setY(rand.nextInt(dimension.height - 90));
        }          
        sc.addSpriteSpriteCollisionListener(Ball.class, Block.class, new SpriteSpriteCollisionListener<Ball, Block>() {
            @Override
            public void collision(Ball sp1, Block sp2) {
                Random random = new Random();
                int rand = random.nextInt(101);
                double ballCenterX = sp1.getX() + sp1.getWidth() / 2;
                double ballCenterY = sp1.getY() + sp1.getHeight() / 2;
                double vx = sp1.getVelX();
                double vy = sp1.getVelY();
                double blockCenterX = sp2.getX() + sp2.getWidth() / 2;
                double blockCenterY = sp2.getY() + sp2.getHeight() / 2;
                double dx = Math.abs(ballCenterX - blockCenterX);
                double dy = Math.abs(ballCenterY - blockCenterY);
                double sumHalfWidth = (sp1.getWidth() + sp2.getWidth()) / 2;
                double sumHalfHeight = (sp1.getHeight() + sp2.getHeight()) / 2;
                if (dx < sumHalfWidth && dy < sumHalfHeight) {
                    double overlapX = sumHalfWidth - dx;
                    double overlapY = sumHalfHeight - dy;
                        if (overlapX > overlapY) {
                            sp1.setVel(vx, -vy);
                        } else {
                        sp1.setVel(-vx, vy);
                    }
                }
                if (rand > 90){
                    BarPowerup barpowerup = new BarPowerup(sc);
                    barpowerup.setX(sp2.getX());
                    barpowerup.setY(sp2.getY());
                }
                else if (rand > 85){
                    BallPowerup ballpowerup = new BallPowerup(sc);
                    ballpowerup.setX(sp2.getX());
                    ballpowerup.setY(sp2.getY());
                }
                points += 10;
                sp2.setActive(false);
                if (blocknum == 10) {
                    while (blocknum < 30){
                        int randomboom = random.nextInt(101);
                        if (randomboom > 90) {
                            ExplosiveBlock explosiveblock = new ExplosiveBlock(sc, "Asteroid.png");
                            explosiveblock.setX(random.nextInt(dimension.width));
                            explosiveblock.setY(random.nextInt(dimension.height - 90));
                        }
                        else{
                            Block sblock = new Block(sc, "UFO.png");
                            }
                        rand = random.nextInt(101);
                    }
                    nextlevel(sc);
                }
            }
        });
        sc.addSpriteSpriteCollisionListener(Ball.class, ExplosiveBlock.class, new SpriteSpriteCollisionListener<Ball, ExplosiveBlock>() {
            @Override
            public void collision(Ball sp1, ExplosiveBlock sp2) {
                double ballCenterX = sp1.getX() + sp1.getWidth() / 2;
                double ballCenterY = sp1.getY() + sp1.getHeight() / 2;
                double vx = sp1.getVelX();
                double vy = sp1.getVelY();
                double blockCenterX = sp2.getX() + sp2.getWidth() / 2;
                double blockCenterY = sp2.getY() + sp2.getHeight() / 2;
                double dx = Math.abs(ballCenterX - blockCenterX);
                double dy = Math.abs(ballCenterY - blockCenterY);
                double sumHalfWidth = (sp1.getWidth() + sp2.getWidth()) / 2;
                double sumHalfHeight = (sp1.getHeight() + sp2.getHeight()) / 2;
                if (dx < sumHalfWidth && dy < sumHalfHeight) {
                    double overlapX = sumHalfWidth - dx;
                    double overlapY = sumHalfHeight - dy;
                        if (overlapX > overlapY) {
                            sp1.setVel(vx, -vy);
                        } else {
                        sp1.setVel(-vx, vy);
                    }
                }
                Shrapnel shrapnel1 = new Shrapnel(sc, "Shrapnel.png");
                shrapnel1.setX(sp2.getX() - 5);
                shrapnel1.setY(sp2.getY());
                shrapnel1.setVel(-3,3);
                Shrapnel shrapnel2 = new Shrapnel(sc, "Shrapnel.png");
                shrapnel2.setX(sp2.getX() + 5);
                shrapnel2.setY(sp2.getY());
                shrapnel2.setVel(3,3);
                points += 30;
                sp2.setActive(false);
                if (blocknum == 10) {
                    while (blocknum < 30){
                        Random random = new Random();
                        int randomboom = random.nextInt(101);
                        if (randomboom > 65) {
                            ExplosiveBlock explosiveblock = new ExplosiveBlock(sc, "Asteroid.png");
                            explosiveblock.setX(random.nextInt(dimension.width));
                            explosiveblock.setY(random.nextInt(dimension.height - 90));
                        }
                        else{
                            Block sblock = new Block(sc, "UFO.png");
                        }
                    }
                    nextlevel(sc);
                }
            }
        });
        sc.addSpriteSpriteCollisionListener(BallPowerup.class, Bar.class, new SpriteSpriteCollisionListener<BallPowerup, Bar>() {
            @Override
            public void collision(bumpgame.BallPowerup sp1, bumpgame.Bar sp2) {
                Ball ball = new Ball(sc, "ball.png");
                Ball ball2 = new Ball(sc, "ball.png");
                ball.setX(sp2.getCenterX());
                ball.setY(350);
                ball2.setX(sp2.getCenterX() + 25);
                ball2.setY(350);
                ball2.setVel(1.75, -1.75);
                sp1.setActive(false);
            }
        });       
        sc.addSpriteSpriteCollisionListener(Shrapnel.class, ExplosiveBlock.class, new SpriteSpriteCollisionListener<Shrapnel, ExplosiveBlock>() {
            @Override
            public void collision(bumpgame.Shrapnel sp1, bumpgame.ExplosiveBlock sp2) {
                Shrapnel shrapnel1 = new Shrapnel(sc, "Shrapnel.png");
                shrapnel1.setX(sp2.getX() - 5);
                shrapnel1.setY(sp2.getY());
                shrapnel1.setVel(-3,3);
                Shrapnel shrapnel2 = new Shrapnel(sc, "Shrapnel.png");
                shrapnel2.setX(sp2.getX() + 5);
                shrapnel2.setY(sp2.getY());
                shrapnel2.setVel(3,3);
                sp1.setActive(false);
                sp2.setActive(false);
                points += 30;
                if (blocknum == 10) {
                    while (blocknum < 30){
                        Random random = new Random();
                        int randomboom = random.nextInt(101);
                        if (randomboom > 65) {
                            ExplosiveBlock explosiveblock = new ExplosiveBlock(sc, "Asteroid.png");
                            explosiveblock.setX(random.nextInt(dimension.width));
                            explosiveblock.setY(random.nextInt(dimension.height - 90));
                        }
                        else{
                            Block sblock = new Block(sc, "UFO.png");
                        }
                    }
                nextlevel(sc);
                }
            }
        });     
        sc.addSpriteSpriteCollisionListener(Shrapnel.class, Block.class, new SpriteSpriteCollisionListener<Shrapnel, Block>() {
            @Override
            public void collision(bumpgame.Shrapnel sp1, bumpgame.Block sp2) {
                sp1.setActive(false);
                sp2.setActive(false);
                points += 10;
                if (blocknum == 10) {
                    while (blocknum < 30){
                        Random random = new Random();
                        int randomboom = random.nextInt(101);
                        if (randomboom > 65) {
                            ExplosiveBlock explosiveblock = new ExplosiveBlock(sc, "Asteroid.png");
                            explosiveblock.setX(random.nextInt(dimension.width));
                            explosiveblock.setY(random.nextInt(dimension.height - 90));
                        }
                        else{
                            Block sblock = new Block(sc, "UFO.png");
                            }
                    }
                    nextlevel(sc);
                }
            }
        });     
        sc.addSpriteSpriteCollisionListener(BarPowerup.class, Bar.class, new SpriteSpriteCollisionListener<BarPowerup, Bar>() {
            @Override
            public void collision(bumpgame.BarPowerup sp1, bumpgame.Bar sp2) {
                sp2.increasebar(8);
                sp1.setActive(false);
            }
        });       
        sc.addSpriteSpriteCollisionListener(Ball.class, Bar.class, new SpriteSpriteCollisionListener<Ball, Bar>() {
            @Override
            public void collision(bumpgame.Ball sp1, bumpgame.Bar sp2) {
                double vx = (sp1.getVelX());
                double vy = -(sp1.getVelY());  
                sp1.setVel(vx, vy);
            }
        });
        sc.addSpriteSpriteCollisionListener(Ball.class, Border.class, new SpriteSpriteCollisionListener<Ball, Border>() {
            @Override
            public void collision(Ball sp1, Border sp2) {
                double ballCenterX = sp1.getX() + sp1.getWidth() / 2;
                double ballCenterY = sp1.getY() + sp1.getHeight() / 2;
                double vx = sp1.getVelX();
                double vy = sp1.getVelY();
                double blockCenterX = sp2.getX() + sp2.getWidth() / 2;
                double blockCenterY = sp2.getY() + sp2.getHeight() / 2;
                double dx = Math.abs(ballCenterX - blockCenterX);
                double dy = Math.abs(ballCenterY - blockCenterY);
                double sumHalfWidth = (sp1.getWidth() + sp2.getWidth()) / 2;
                double sumHalfHeight = (sp1.getHeight() + sp2.getHeight()) / 2;
                if (dx < sumHalfWidth && dy < sumHalfHeight) {
                    double overlapX = sumHalfWidth - dx;
                    double overlapY = sumHalfHeight - dy;
                        if (overlapX > overlapY) {
                            sp1.setVel(vx, -vy);
                        } else {
                        sp1.setVel(-vx, vy);
                    }
                }
            }
        });
    }
}