public class Terrestrial extends Animal {
    protected int nbrlegs ;
    public Terrestrial(){

    }
    public Terrestrial(String family, String name, int age ,boolean isMammal, int nbrlegs){
        super(family, name, age, isMammal);
        this.nbrlegs = nbrlegs;
    }
    @Override
    public String toString(){
        return super.toString()+", nbrlegs="+nbrlegs;
    }
}
