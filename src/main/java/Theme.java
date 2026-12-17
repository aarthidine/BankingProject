interface Button {
    void show();
}
interface Checkbox{
    void check();
}
class lightbutton implements Button {
    @Override
     public void show(){
        System.out.println("light button ");
    }
}
class darkbutton implements Button {
    @Override
    public void show(){
        System.out.println("dark button ");
    }
}
class lightcheckbox implements Checkbox {
    @Override
    public void check(){
        System.out.println("light checkbox  ");
    }
}
class darkcheckbox implements Checkbox {
    @Override
    public void check(){
        System.out.println("dark checkbox  ");
    }
}







