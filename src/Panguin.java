public class Panguin extends aquatic {
protected float swimmingdepth;
public Panguin(){

}
public Panguin(String family, String name, int age ,boolean isMammal, String habitat,float swimmingdepth) {
    super(family,name,age,isMammal,habitat);
    this.swimmingdepth=swimmingdepth;
}
@Override
    public String toString(){
    return super.toString()+" swimming depth:"+swimmingdepth;
}
}
