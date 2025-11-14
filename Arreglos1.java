import java.util.*;
public class Arreglos1{
public static void main(String args[]){
	int arreglo[]=new int [5];
	Scanner sc= new Scanner(System.in);
		for(int a=0; a<5;a++){
	arreglo[a]=sc.nextInt();
}
		for(int a=0; a<5;a++){	
		System.out.print(arreglo[a]+",");
}
}
}