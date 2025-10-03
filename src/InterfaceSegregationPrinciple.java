interface Worker {
    void work();
}

interface Eater {
    void eat();
}

interface Sleeper {
    void sleep();
}

class HumanWorker implements Worker, Eater, Sleeper {
    @Override
    public void work() {
        System.out.println("========================");
        System.out.println("человек начал работать");
    }

    @Override
    public void eat() {
        System.out.println("========================");
        System.out.println("человек ест, чтобы восстановить силы");
    }

    @Override
    public void sleep() {
        System.out.println("========================");
        System.out.println("человек лег спать");
    }
}

class RobotWorker implements Worker {
    @Override
    public void work() {
        System.out.println("========================");
        System.out.println("робот выполняет работу без усталости");
    }
}