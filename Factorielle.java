package tp_exception;

class Factorielle
{ public static void main (String[] args) throws Sup20Exception, NegativeException
{
int i, nbEntiers=0, factorielle=1;
int ancien;
try {
nbEntiers= Integer.parseInt(args[0]);
if(nbEntiers<0) {
	throw new NegativeException();
}
if(nbEntiers>20) {
	throw new Sup20Exception();
	
}
for (i=2;i<= nbEntiers;i++)
{
ancien=factorielle;
factorielle *= i;
}}
catch(ArrayIndexOutOfBoundsException e) {
	System.out.println("tu dois passer un parametre !!");
	return;
}
catch(NegativeException e) {
	System.out.println("tu dois passer un entier positive!!");
	return;
}
catch(Sup20Exception e) {
	System.out.println("tu dois passer un entier <20 ");
	return;

}
catch(NumberFormatException  e) {
	System.out.println("tu dois passer un entier !!!! ");
	return;
	
}
System.out.println(" Voila la factorielle des "+ nbEntiers +
" premiers entiers : "+ factorielle );
}}
