import java.util.*;

public class databaseservice {

    public static List<item> data = new ArrayList<>();

    public static void add(item i){
        data.add(i);
    }

    public static List<item> getall(){
        return data;
    }

    public static item getone(int id){

        for(item x : data){
            if(x.id == id){
                return x;
            }
        }

        return null;
    }

    public static void updatE(int id,double price,int q){

        item x = getone(id);

        if(x != null){
            x.price = price;
            x.quantiti = q;
        }

    }

    public static void del(int id){

        for(int i=0;i<data.size();i++){
            if(data.get(i).id == id){
                data.remove(i);
            }
        }

    }

}