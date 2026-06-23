class Animal {
    public void canFly() {
        System.out.println("I can fly");
    }

    static void canWalk() {
        System.out.println("I can walk");
    }
}

class Bird extends Animal {
    public void canSwim() {
        System.out.println("I can swim");
    }
}

class Mammal extends Animal {
    public void canRun() {
        System.out.println("I can run");
    }
}
