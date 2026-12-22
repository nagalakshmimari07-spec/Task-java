class Passengers{
    String name;
    int weight;
    String travelClass;
    Passengers(String name){
        this.name=name;
        this.weight=15;
        this.travelClass="Economy";
    }
    Passengers(String name,int weight){
        this.name=name;
        this.weight=weight;
        this.travelClass="Economy";
    }
    Passengers(String name,int weight,String travelClass){
        this.name=name;
        this.weight=weight;
        this.travelClass=travelClass;
    }

    void calculateFee(){
        int freeWeight;
        int rate;

        if (travelClass.equalsIgnoreCase("Economy")){
            freeWeight=15;
            rate=200;
        } else {
            freeWeight=25;
            rate=100;
        }
        int fee=0;
        if (weight>freeWeight) {
            fee=(weight-freeWeight) *rate;
        }
        System.out.println(name + ": " +fee);
    }
}
class Main{
    public static void main(String[] args){
        Passengers p1=new Passengers("Arun");
        Passengers p2=new Passengers("Meera",20);
        Passengers p3=new Passengers("Ravi",30,"Business");
        p1.calculateFee();
        p2.calculateFee();
        p3.calculateFee();
    }
}