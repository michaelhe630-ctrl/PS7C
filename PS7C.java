
import java.util.ArrayList;
public class PS7C {
    public static void main (String[] args) {
        int e =9;
        System.out.println(Eratosthenes(e));
        int m = 120;
        System.out.println(Goldbach(m));
        int a = 9801;
        int b = 104843;
        System.out.println(add(a, b));
    }

    public static ArrayList<Integer> Eratosthenes (int p) {
        ArrayList<Integer> n = new ArrayList();
        for (int i = 2; i<=p; i++) {
            n.add(i);
        }
        for (int i=0; i<n.size(); i++) {
            int prime = n.get(i);
            for (int j = i+1; j<n.size(); j++){
                if (n.get(j) % prime ==0) {
                    n.remove(j);
                    j--;
                }
            }
        }
        return n;
    }

    public static String Goldbach (int even) {
        ArrayList<Integer> primes = Eratosthenes(even);
        for (int i = 0; i < primes.size(); i++) {
            int p = primes.get(i);
            int q = even - p;
            if (primes.contains(q)) {
                return even + " = " + p + " + " + q;
            }
        }
        return "No combination found";
    }

    public static ArrayList<Integer> add(int wang, int cong) {
        ArrayList<Integer> j = new ArrayList<>();
        ArrayList<Integer> k = new ArrayList<>();
        return (addBigInt(j, k));
    }

    public static ArrayList<Integer> addBigInt(ArrayList<Integer> a, ArrayList<Integer> b){
        ArrayList<Integer> sum = new ArrayList<>();
        if(a.size() < b.size()){
            while(a.size() < b.size()){
                a.add(0,0);
            }
        }else if(a.size() > b.size()){
            while(a.size() > b.size()){
                b.add(0,0);
            }
        }

        for(int i = 0; i < a.size(); i++){
            sum.add(a.get(i) + b.get(i));
        }

        for(int i = a.size()-1; i > 0; i--){
            if(sum.get(i) > 9){
                sum.set(i,sum.get(i)-10);
                sum.set(i-1,sum.get(i-1)+1);
            }
        }

        if(sum.get(0) > 9){
            sum.set(0,sum.get(0)-10);
            sum.add(0,1);
        }
        
        return sum;
    }
}