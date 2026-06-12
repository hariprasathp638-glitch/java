abstract class bike {
    abstract void startBike();
    abstract void stopBike();
}

abstract class car extends bike {
    void startBike() {
        System.out.println("bike started");
    }
}

class engine extends car {
    void stopBike() {
        System.out.println("bike stopped");
    }
}

class multiabstract {
    public static void main(String[] args) {
        engine o = new engine();
        o.startBike();
        o.stopBike();
    }
}