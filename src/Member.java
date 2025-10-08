public class Member {
    protected  final  String id ;
    protected  final String name;
    protected  final  int maxBoooksAllowed;

    public Member( String id , String name , int maxBoooksAllowed)
    {
        this.id = id;
        this.name = name ;
        this.maxBoooksAllowed = maxBoooksAllowed ;
    }
     public  String  getId() { return  id ;}
    public  String getName() {return  name;}
    public  int getMaxBoooksAllowed() { return maxBoooksAllowed ;}
}
