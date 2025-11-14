import java.util.Scanner;
public class EjemploB{
	public static void main(String args[]){
	int arreglo [] = new int [5];
	Scanner sc = new Scanner(System.in);
	for( int i=0; i<5; i++){
	arreglo[i] = sc.nextInt();
	
		}
	for( int i=0; i<5; i++){
System.out.print(arreglo[i]);
		}	
}
}