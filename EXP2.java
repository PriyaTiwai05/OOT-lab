// Online Java Compiler (Editor)
// Write and run Java online using this editor.
public class EXP2{
static int objectCount = 0;
    EXP2(){
        ++objectCount;
    }
    int add(int var1 ,int var2){
        return var1+var2;
    
    }
    int add(int var1 , int var2, int var3){
        return var1+var2+var3;
    }
    double add(double var1 , double var2){
        return var1+var2;
    }
    static void DisplayObjectCount(){
        System.out.println("Total object "+ objectCount);
    }
    public static void main(String[] var0){
        EXP2 var1 = new EXP2();
        EXP2 var2 = new EXP2();
        EXP2 var3 = new EXP2();

        System.out.println(" Addition "+ var1.add(2,3));
        System.out.println(" Addition "+ var2.add(2,3,7));
        System.out.println(" Addition "+ var3.add(2.6,3.9));
        DisplayObjectCount();
        
    }
}