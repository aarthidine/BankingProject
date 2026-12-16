interface Food{
     public void eat();
}
class pizza implements Food {
    @Override
     public void eat() {
        System.out.println("food through pizza");
    }
}
class burger implements Food {
    @Override
     public void eat() {
        System.out.println("food through buruger");
    }
}
class pasta implements Food{
    @Override
     public void eat(){
        System.out.println("food through pasta ");
    }

}

