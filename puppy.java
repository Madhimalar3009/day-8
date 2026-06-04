class puppy extends Animals
{
void weep()
{
System.out.println("cute");
}
public static void main(String[] args)
{
puppy p=new puppy();
p.eat();

p.weep();
}
}