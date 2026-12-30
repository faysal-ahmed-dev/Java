public class Human {

    void run(){
        System.out.println("Running 5 km/h");
    }

    void run(boolean dogBehind){
        if(dogBehind == true){
            System.out.println("Running 10 km/h");
        } else {
            System.out.println("Running 5 km/h");
        }
    }


    static void main(String[] args) {
        Human human = new Human();

        human.run(true);
    }
}
