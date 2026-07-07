package Decorator_Pattern;

public class MarioDecoratorDesign {
    
     interface Icharacter
    {
        void getabilites();
    }
    class Mario implements Icharacter
    {
        @Override
        public void getabilites()
        {
            System.out.println("You are mario . You have basic power");
        }
    }

    abstract class Decorator implements Icharacter
    {
        protected Icharacter one;
        Decorator(Icharacter ch)
        {
            this.one = ch;
        }
    }

    class HeightPower extends Decorator
    {
        HeightPower(Icharacter ch)
        {
            super(ch);
        }
        @Override
        public void getabilites()
        {
            super.one.getabilites();
            System.out.println("Now Mario has height power");

        }
    }
    
    class FirePower extends Decorator
    {
        FirePower(Icharacter ch)
        {
            
            super(ch);
        }
        @Override
        public void getabilites()
        {
            super.one.getabilites();
            System.out.println("Now Mario has Fire power");

        }
    }
    
    class FlyingPower extends Decorator
    {
        FlyingPower(Icharacter ch)
        {
            
            super(ch);
        }
        @Override
        public void getabilites()
        {
            super.one.getabilites();
            System.out.println("Now Mario has Flying power");

        }
    }
    
    public static void main(String[] args) {
        MarioDecoratorDesign md = new MarioDecoratorDesign();
         Icharacter mario = md.new HeightPower(md.new FirePower(md.new FlyingPower(md.new Mario())));
         mario.getabilites();
    }

}
