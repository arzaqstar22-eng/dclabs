package singly_linledlist;

public class main {
    public  static void main(String[] args) {
        singlylinkedlist<String> slist= new singlylinkedlist<String>();
      slist.addfirst("roro");
        slist.addfirst("soso");
        slist.addfirst("lolo");
        slist.addfirst("jojo");
        System.out.print(slist.getfirst());
        System.out.println(slist.getlist());
        slist.addlast("toto");
        slist.removefirst();
        slist.display();




    }
}
