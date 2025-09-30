package Test;
import Clases.*;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EmpleadoTest {

	Empleado empleado = new Empleado();
	
	
	@Test
	void testCalculoNominaBruta() {
		assertEquals(2500, empleado.calculoNominaBruta(TipoEmpleado.Encargado, 100, 0));
		assertEquals(2600, empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1100, 0));
		assertEquals(2700, empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1600, 0));
		
		assertEquals(2660, empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1400, 2));
		
		
		assertEquals(2000, empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 100, 0));
		assertEquals(2100, empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1100, 0));
		assertEquals(2200, empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1600, 0));
		
		assertEquals(2160, empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1400, 2));
	}
	
	@Test
	void testcalculoNominaNeta() {
		assertEquals(2000, empleado.calculoNominaNeta(2000));
		assertEquals(2200*0.85f, empleado.calculoNominaNeta(2200));
		assertEquals(2600*0.88f, empleado.calculoNominaNeta(2600));
	}

}
