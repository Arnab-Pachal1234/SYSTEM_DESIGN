public class main {
    static interface clonable{
        clonable myclone();
    }
    static class NPC implements clonable{
        String name;
        int health;
        int power;
        NPC(String s,int h,int p){
            this.name = s;
            this.health = h;
            this.power = p;
        }
        NPC(NPC copy){
            this.name = copy.name;
            this.health = copy.health;
            this.power = copy.power;
        }
        
        @Override
        public clonable myclone(){
            return new NPC(this);
        }
        public NPC shallowCopy(){
            return this;
        }
        

    }
    public static void main(String[] args) {
        NPC alien = new NPC("Arnab",12,80);
        NPC alien2 = (NPC)alien.myclone();
        System.out.println(alien2.name + " "+alien2.power);
        NPC shallowcopy = alien.shallowCopy();
        if(alien.equals(shallowcopy)){
            System.out.println("This both are same");
        }
        else{
            System.out.println("this both are diff");
        }
    }
    
}
