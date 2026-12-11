package Day01;

public class Interface {
    public static void main(String[] args) {
        new Dog().helloName("Tom");
        new Cat().helloName("Yummy");
    }
}

interface myInter {
    void helloName(String name); // no need to add public as implicitly public
}

class Dog implements myInter {
    public void helloName(String name) { // When overriding or implementing a method, the visibility must stay the same
                                         // or become more permissive—never less.
        System.out.println("I am a dog, my name is " + name);
    }
}

class Cat implements myInter {

    public void helloName(String name) {
        System.out.println("I am a cat named " + name);
    }
}