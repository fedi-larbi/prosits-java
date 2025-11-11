public class Dolphin extends aquatic {
protected float swimmingspeed;
public Dolphin() {

}
public Dolphin(String family, String name, int age ,boolean isMammal, String habitat,float swimmingspeed) {
    super(family,name,age,isMammal,habitat);
    this.swimmingspeed=swimmingspeed;
}
@Override
    public void swim(){
    System.out.println("Swimming speed");
}
@Override
    public String toString(){
    return super.toString()+" swimming speed:"+swimmingspeed;
}
}
