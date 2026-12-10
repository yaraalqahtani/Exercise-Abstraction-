//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    MovablePoint movablePoint1=new MovablePoint(3,8,0,5);
    System.out.println("++++++++movablePoint1+++++++");
    movablePoint1.moveDown();
    System.out.println("  moveDown  "+movablePoint1);
    movablePoint1.moveUp();
    System.out.println("  moveUp  "+movablePoint1);
    movablePoint1.moveLeft();
    System.out.println("  moveLeft  "+movablePoint1);
    movablePoint1.moveRight();
    System.out.println("  moveRight  "+movablePoint1);

    System.out.println("++++++++movablePoint2+++++++");
    MovablePoint movablePoint2=new MovablePoint(8,9,8,0);
    movablePoint2.moveDown();
    System.out.println("  moveDown  "+movablePoint2);
    movablePoint2.moveUp();
    System.out.println("  moveUp  "+movablePoint2);
    movablePoint2.moveLeft();
    System.out.println("  moveLeft  "+movablePoint2);
    movablePoint2.moveRight();
    System.out.println("  moveRight  "+movablePoint2);

    System.out.println("++++++++movablePoint3+++++++");
    MovablePoint movablePoint3=new MovablePoint(7,3,0,7);
    movablePoint3.moveDown();
    System.out.println("  moveDown  "+movablePoint3);
    movablePoint3.moveUp();
    System.out.println("  moveUp  "+movablePoint3);
    movablePoint3.moveLeft();
    System.out.println("  moveLeft  "+movablePoint3);
    movablePoint3.moveRight();
    System.out.println("  moveRight  "+movablePoint3);




}
