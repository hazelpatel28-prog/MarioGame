import java.awt.*;

public class Mario {
    String name;
    Image image;
    int xpos;
    int ypos;
    int speed;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;

    public Mario(){
        hitbox = new Rectangle(xpos, ypos, width, height);
        //convention for making a rectangle
    }

    public Mario(int xposInput, int yposInput, double dxInput, double dyInput, int widthInput, int heightInput){
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        hitbox = new Rectangle(xpos, ypos, width, height);
    }

    /*
    public void move(char key){
        if (key == 'a') xpos -=speed;
        else if (key == 'd') xpos += speed;
        else if (key == 'w') ypos += speed;
        else if (key == 's') ypos -= speed;
    }
    */
    public static void main(String[] args) {

    }
}
