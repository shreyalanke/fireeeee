package app;
import java.util.Random;

import processing.core.PVector;

class Particle {
    static PVector gravityVector = new PVector(0,-0.1f);
    static Random random = new Random();
    PVector pos;
    PVector vel;
    Main sketch;
    int immision = 100;
    public Particle(float x,float y,Main main){
        pos = new PVector(x,y);
        vel = new PVector(0,random.nextFloat()*2);
        vel.rotate(random.nextFloat()*3.1415927f*2);
        sketch = main;
    }

    void draw(){
        sketch.noStroke();
        sketch.fill(255,0,0,immision);
        sketch.circle(pos.x, pos.y, 2);
    }

    public boolean update() {
        if(immision < 1){
            return false;
        }
        vel.mult(0.97f);
        vel.add(gravityVector);
        pos.add(vel);
        immision--;
        return true;
    }
}
