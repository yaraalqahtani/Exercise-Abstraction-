public class MovablePoint implements Movable{
//    -x:int
    private int x;
//-y:int
private int y;
//-xSpeed:int
private int xSpeed;
//-ySpeed:int
private int ySpeed;
//+MovablePoint(int x, int y, int xSpeed , int ySpeed)

    public MovablePoint(int x, int y, int xSpeed , int ySpeed){
this.x=x;
this.y=y;
this.xSpeed=xSpeed;
this.ySpeed=ySpeed;
    }
//+moveUp():void

    @Override
    public void moveUp() {
         y+=ySpeed;
    }

//+moveDown():void

    @Override
    public void moveDown() {
         y -= ySpeed;
    }

//+moveLeft():void

    @Override
    public void moveLeft() {
         x -= xSpeed;
    }

//+moveRight():void


    @Override
    public void moveRight() {
         x+=xSpeed;
    }

    @Override
    public String toString() {
        return " x "+x +" y "+y+" xSpeed " +xSpeed+" ySpeed "+ySpeed;
    }
}
