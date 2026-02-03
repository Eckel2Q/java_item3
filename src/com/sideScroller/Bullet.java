package com.sideScroller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Bullet {
	
	double x;
	double y;
	double dx;
	int width = 8;
	int height = 8;
	double speed = 5.0;
	
	public Bullet(double x, double y, double direction) {
		this.x = x;
		this.y = y;
		this.dx = direction * speed;
	}
	
	public void update() {
		x += dx;
	}
	
	public void draw(Graphics g, int camX, int camY) {
		g.setColor(Color.YELLOW);
		g.fillOval((int) (camX + x - width / 2), (int) (camY + y - height / 2), width, height);
	}
	
	public Rectangle getBounds() {
		return new Rectangle((int)(x - width/2), (int)(y - height/2), width, height);
	}
    
    public double getX() { return x; }
    public double getY() { return y; }
}
