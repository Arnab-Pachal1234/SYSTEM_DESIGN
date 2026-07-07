package commandDesignPattern;

public class commandDesignPattern {
    interface Icommand
    {
        void execute();
        void undo();
    }
     class Remote
    {
        Icommand arr[];
        boolean state[];
        int switches;
        Remote(int num)
        {
            this.switches = num;
            arr = new Icommand[num];
            state = new boolean[num];
        }
        void setCommand(int index,Icommand cmd)
        {
            if(index<1 || index>switches) 
                {
                    System.out.println("This is not a valid swich");
                }
                else{
                this.arr[index-1]=cmd;
                }
        }
        void pressButton(int index)
        {
            if(index<1 || index>switches) 
                {
                    System.out.println("This is not a valid switch");
                }
            else{
                if(state[index-1])
                    {
                        this.arr[index-1].undo();
                        state[index-1]=false;
                    }
                    else
                        {
                            this.arr[index-1].execute();
                            state[index-1]=true;
                        }
                    }
        }
    }
    class Light
    {
        int num;
        Light(int n)
        {
            this.num = n;
        }
        void on()
        {
            System.out.println("The Light "+num+" :💡 is On");
        }
        void off()
        {
            System.out.println("The Light "+num+" :💡 is Off");
        }
    }
     class Fan
    {
        int num;
        Fan(int n)
        {
            this.num = n;
        }
        void on()
        {
            System.out.println("The Fan "+num+" :🪭 is On");
        }
        void off()
        {
            System.out.println("The Fan "+num+" :🪭 is Off");
        }
    }

    class LightCommand implements Icommand
    {
        Light lt;
        
        LightCommand(Light lt)
        {
            this.lt = lt;
          
        }
        public void execute()
        {
           lt.on();
        }
        public void undo()
        {
            lt.off();
        }
    }
     class FanCommand implements Icommand
    {
        Fan ft;
        
        FanCommand(Fan ft)
        {
            this.ft = ft;
          
        }
        public void execute()
        {
           ft.on();
        }
        public void undo()
        {
            ft.off();
        }
    }

    public static void main(String[] args) {
        commandDesignPattern com =  new commandDesignPattern();
        Remote myRemote = com.new Remote(4);
        Light one = com.new Light(1);
         Light two = com.new Light(2);
        Fan fone = com.new Fan(1);
        Fan ftwo = com.new Fan(2);
        Icommand light1 = com.new LightCommand(one);
        Icommand light2 = com.new LightCommand(two);
        Icommand fan1 = com.new FanCommand(fone);
        Icommand fan2 = com.new FanCommand(ftwo);

        myRemote.setCommand(1, light1);
        myRemote.setCommand(2, fan1);
         myRemote.setCommand(3, light2);
        myRemote.setCommand(4, fan2);

        //on stage
        myRemote.pressButton(1);
        myRemote.pressButton(2);
        myRemote.pressButton(3);
        myRemote.pressButton(4);
        
        //off stage
        myRemote.pressButton(1);
        myRemote.pressButton(2);
        myRemote.pressButton(3);
        myRemote.pressButton(4);

    }
}
