package Q6;

public class Dog extends Pet {
    private double weight;

    @Override
    public String speak(){
        return "Woof! woof!";
    }

    public double getWeight(){
        return weight;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }
}

