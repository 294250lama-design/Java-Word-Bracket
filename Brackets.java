public class Brackets
{
    public static String p9(String str,String part){
        int i=0;//breadturkeymayobread bread
String result="";
int startIndex=str.indexOf(part);//0
   if(startIndex==-1){
      return"";
   }
i= startIndex+ part.length();//1+5=6      6 16
System.out.println("before loop "+i);
while(i<str.length()){//5 20 6 20
   int endIndex=str.indexOf(part,i);// obreadturkeymayobread 
   System.out.println("End Index "+endIndex);
   if(endIndex==-1){
      break;
   }
   if(i<endIndex){
   result+=str.substring(i,endIndex);
   System.out.println("I<endIndex "+result);
   }
   i=endIndex+part.length();
   System.out.println("I= "+i);
}
return result;
    }
    public static void main(String[] args)
    {
        System.out.println(p9("obreadturkeymayobread","bread"));
    }
}
