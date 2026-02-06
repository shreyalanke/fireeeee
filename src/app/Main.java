package app;

import processing.core.PApplet;
import processing.event.MouseEvent;

public class Main extends PApplet{
    Emmiter e;
    public static void main(String[] args) {
        PApplet.main("app.Main");
    }

    @Override
    public void settings(){
        size(400, 400,P2D);
        smooth(8);
        e = new Emmiter(200, 350,this);
    }

    @Override
    public void draw(){
        background(200,200,200);
        e.update();
        e.draw();
    }

    @Override
    public void mouseMoved(MouseEvent event) {
        
        super.mouseMoved(event);
    }
}