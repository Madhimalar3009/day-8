interface vehicle
{
void start();
}
class car implements vehicle{
public void start()
{
System.out.println("car starts");
}
}
class Main{
public static void main(String[] args)
{
vehicle v=new car();

v.start();
}
}