class ani {
void sound() {
System.out.println("animal makes sound");
}
}
class doo extends ani {
@Override
void sound() {
System.out.println("dog barks");
}
}
class ca extends ani {
@Override
void sound() {
System.out.println("cat meows");
  }
}
class maint {
public static void main(String[] args) {
ani a;
a = new doo();
a.sound();
a = new ca();
a.sound();
}
}

