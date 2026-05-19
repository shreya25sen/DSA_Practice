class Box{
    int l;
    int b;
    int h;

    void setData(int length,int breadth, int height){
        l=length;
        b=breadth;
        h=height;
        Vol(l,b,h);
    }
    int Vol(int l,int b,int h){
        int v=l*b*h;
        return v;
    }}
    class Demo{
        public static void main(String args[]){
            Box b1=new Box();
            b1.setData(1,2,3);
            int v1=b1.Vol(1,2,3);
            System.out.println("1st box vol:"+v1);

            Box b2=new Box();
            b2.setData(1,2,3);
            int v2=b2.Vol(4,5,6);
            System.out.println("2md box vol:"+v2);

            if(v1>v2){
                System.out.println("v1 big");
            }else{
                System.out.println("v2 big");
            }


        }
    }

