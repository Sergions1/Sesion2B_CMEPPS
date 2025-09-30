package Clases;

public class Empleado {
	
	public float calculoNominaBruta(TipoEmpleado tipo, float ventasMes, float horasExtra) {
		float nominaBruta = 0;
		if (tipo == TipoEmpleado.Vendedor)
			nominaBruta = 2000;
		else if(tipo == TipoEmpleado.Encargado)
			nominaBruta = 2500;
		
		if(ventasMes > 1000 && ventasMes < 1500)
			nominaBruta += 100;
		else if (ventasMes >= 1500)
			nominaBruta += 200;
		
		if (horasExtra > 0)
			nominaBruta += horasExtra*30;
		
		return nominaBruta;
	}
	
	public float calculoNominaNeta(float nominaBruta) {
		if (2100 < nominaBruta && nominaBruta < 2500) 
			return nominaBruta * 0.85f;
		else if (nominaBruta > 2500)
			return nominaBruta * 0.88f;
		else 
			return nominaBruta;
			
	}
}
