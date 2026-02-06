package app;

import java.util.ArrayList;

import processing.core.PVector;

public class Emmiter {
    Main sketch;
    PVector pos;
    ArrayList<Particle> particles = new ArrayList<>();
    public Emmiter(int x,int y, Main main){
        pos = new PVector(x,y);
        sketch = main;
    }

    public void draw(){
        for (Particle particle : particles) {
            particle.draw();
        }
    }

    void update(){
        ArrayList<Particle> newParticles = new ArrayList<>();
        for (Particle particle : particles) {
            if(particle.update()){
                newParticles.add(particle);            
            }
        }
        for (int i = 0; i < 100; i++) {
            newParticles.add(new Particle(pos.x, pos.y, sketch));
        }
        particles = newParticles;
    }
}
