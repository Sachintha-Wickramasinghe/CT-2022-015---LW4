package Q6;

public class Cat extends Pet {
    private String coatColor;
    @Override
    public String speak(){
        return "Meaw! Meow!";
    }

    public String getCoatColor(){
        return coatColor;
    }

    public void setCoatColor(String coatColor){
        this.coatColor = coatColor;
    }
}
