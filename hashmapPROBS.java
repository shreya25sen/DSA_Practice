import java.util.HashMap;
import java.util.*;
public class hashmapPROBS{

    public static boolean isAnagram(String s, String t){
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
                    //key val  //freq calc(if no rep then only 1 else it ++)
            map.put(ch, map.getOrDefault(ch,0)+1);
            
        }
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(map.get(ch)!=null){
                if(map.get(ch)==1){
                    map.remove(ch);
                }else{
                    map.put(ch,map.get(ch)-1);
                }
            }else{
                return false;
            }
        }
        return map.isEmpty();
    }
    public static String getStart( HashMap<String,String> tickets){
        HashMap<String,String>revMap=new HashMap<>();
        for(String key:tickets.keySet()){
            revMap.put(tickets.get(key),key);
        }
        for(String key:tickets.keySet()){
            if(!revMap.containsKey(key)){
                return key; //starting point
            }
        }
        return null;
    }
    public static void main(String args[]){
        HashMap<String , Integer> hm=new HashMap<>();
        //insert
        // hm.put("India",120);
        // hm.put("china",150);
        // hm.put("usa",100);
        // System.out.println(hm);
        // int a=hm.get("India");
        // System.out.println(a);
        // System.out.println(hm.containsKey("India"));
        // System.out.println(hm.remove("usa"));
        // System.out.println(hm.remove("england"));
        // System.out.println(hm.size());
        // System.out.println(hm.isEmpty());
        // hm.clear();
        // System.out.println(hm.isEmpty());

        hm.put("india",100);
        hm.put("china",150);
        hm.put("us",50);
        hm.put("indonesia",6);
        hm.put("nepal",5);

        Set<String>keys=hm.keySet();
        System.out.println(keys);  //hm.entrySet();

        for(String k: keys) {
            System.out.println( "key= "+k+", value= "+hm.get(k));
        }

        int arr[]={1,3,2,5,1,3,1,5,1};
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                  //key             //frequency of the key
                map.put(arr[i],map.get(arr[i])+1);
            }else{
                map.put(arr[i],1); //if no repetations then only 1
            }
              
            //map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        Set<Integer>keySet=map.keySet();   //set provides a data structure that stores keys
        for(Integer key:keySet){
            if(map.get(key)>arr.length/3){
                System.out.println(key);
            }
        }

        //anagram  O(n)

        String s="tulip";
        String t="lipid";
        System.out.println(isAnagram(s,t));

        HashSet<String>cities=new HashSet<>();
        cities.add("delhi");
        cities.add("kolkata");
        cities.add("dubai");
        cities.add("manipur");

        //iterations in hashset
        //using iterator interface
        // Iterator it=cities.iterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }

        System.out.println(cities);

        //advanced for loop
        for(String city: cities){
            System.out.println(city);
        }

        LinkedHashSet<String>lhs=new LinkedHashSet<>();
        lhs.add("delhi");
        lhs.add("kolkata");
        lhs.add("dubai");
        lhs.add("manipur");

        System.out.println(lhs);

        TreeSet<String>ts=new TreeSet<>();
        ts.add("delhi");
        ts.add("kolkata");
        ts.add("dubai");
        ts.add("manipur");

        System.out.println(ts);
        
        //counting distinct elements
        int num[]={4,3,2,5,6,7,3,4,2,1};
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<num.length;i++){
            set.add(num[i]);
        }
        System.out.println("ans= "+set.size());

        //union and intersection of arrays
        int arr1[]={7,3,9};
        int arr2[]={6,3,9,2,9,4};

        HashSet<Integer> sett=new HashSet<>();
        //union
        for(int i=0;i<arr1.length;i++){
            sett.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            sett.add(arr2[i]);
        }
        System.out.println("union="+sett.size());

        //intersection
        sett.clear();  //clearing prev set to perform the next task
        for(int i=0;i<arr1.length;i++){
            sett.add(arr1[i]);
        }
        int count=0;
        for(int i=0;i<arr2.length;i++){
            if(sett.contains(arr2[i])){
                count++;
                sett.remove(arr2[i]);
            }
        }
        System.out.println("intersection= "+count);

        HashMap<String,String> tickets=new HashMap<>();

        tickets.put("chennai","bengaluru");
        tickets.put("mumbai","delhi");
        tickets.put("goa","chennai");
        tickets.put("delhi","goa");
        String start= getStart(tickets);
        System.out.print(start);
        for(String key:tickets.keySet()){
            System.out.print("-->"+tickets.get(key));
            start=tickets.get(start); //next city after the prev
        }
        System.out.println();

        //largest subarray w sum=0
        int arr3[]={15,-2,2,-8,1,7,10,23};
                //(sum,indx)
        HashMap<Integer,Integer>mapp=new HashMap<>();
        int sum=0;
        int len=0;

        for(int j=0;j<arr3.length;j++){
            sum+=arr3[j];
            if(mapp.containsKey(sum)){
                len=Math.max(len,j-mapp.get(sum));
            }else{
                mapp.put(sum,j);
            }
        }
        System.out.println("largest subarray with sum=0 is: "+len);
        
        //subarray with sum k
        int arr4[]={10,2,-2,-20,10};
        int k=-10;
        HashMap<Integer,Integer> mappp=new HashMap<>();
        //(sum,count)
        mappp.put(0,1);

        int sum1=0;
        int ans=0;

        for(int j=0;j<arr4.length;j++){
            sum1+=arr4[j];
            if(mappp.containsKey(sum1-k)){
                ans+=mappp.get(sum1-k);
            }
            mappp.put(sum1,mappp.getOrDefault(sum1,0 )+1);

        }
        System.out.println(ans);


        
 
        
    }
}