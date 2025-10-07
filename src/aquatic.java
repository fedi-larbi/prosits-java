public class aquatic extends Animal {
 protected String habitat;

 public aquatic(){

 }
 public aquatic(String family, String name, int age ,boolean isMammal, String habitat) {
     super(family,name,age,isMammal);
     this.habitat=habitat;
 }
 public void swim () {
     System.out.println("Swimming");
 }
 @Override
 public String toString(){
     return super.toString() + " habitat: " + habitat;
 }
}
