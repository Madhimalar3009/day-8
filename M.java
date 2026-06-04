interface A{
void displayA();
}
interface B{
void display();
}
class C implement A,B{
public void displayA()
{
System.out.println("Interface A");
}
public void display()
{
System.out.println("Interface B");
}
public void displayB()
{
System.out.println("Interface B");
}
}
class M{
public static void main(Sting[] args)
{
C obj=new C();
obj.displayA();
obj.displayB();
}
}