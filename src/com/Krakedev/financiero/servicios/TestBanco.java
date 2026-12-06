package com.Krakedev.financiero.servicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.Krakedev.financiero.entidades.Cliente;
import com.Krakedev.financiero.entidades.Cuenta;

public class TestBanco {

	@Test
	public void testCrearCuentaCodigosConsecutivos() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("1234567890", "Shirley", "Pérez");

		Cuenta c1 = banco.crearCuenta(cliente);
		Cuenta c2 = banco.crearCuenta(cliente);

		assertEquals("1000", c1.getId());
		assertEquals("1001", c2.getId());
		assertEquals("A", c1.getTipo());
		assertEquals(0.0, c1.getSaldoActual(), 0.0001);
		assertEquals("1234567890", c1.getPropietario().getCedula());
	}

	@Test
	public void testDepositarMontoValido() {
		Banco banco = new Banco();
		Cuenta cuenta = banco.crearCuenta(new Cliente("1", "Ana", "López"));

		boolean resultado = banco.depositar(100, cuenta);

		assertTrue(resultado);
		assertEquals(100.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testDepositarMontoInvalido() {
		Banco banco = new Banco();
		Cuenta cuenta = banco.crearCuenta(new Cliente("1", "Ana", "López"));

		assertFalse(banco.depositar(0, cuenta));
		assertFalse(banco.depositar(-50, cuenta));
		assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testRetirarConSaldoSuficiente() {
		Banco banco = new Banco();
		Cuenta cuenta = banco.crearCuenta(new Cliente("1", "Ana", "López"));
		banco.depositar(200, cuenta);

		assertTrue(banco.retirar(50, cuenta));
		assertEquals(150.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testRetirarSinSaldoSuficiente() {
		Banco banco = new Banco();
		Cuenta cuenta = banco.crearCuenta(new Cliente("1", "Ana", "López"));
		banco.depositar(100, cuenta);

		assertFalse(banco.retirar(500, cuenta));
		assertEquals(100.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	public void testTransferirExitosa() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("1", "Ana", "López");
		Cuenta origen = banco.crearCuenta(cliente);
		Cuenta destino = banco.crearCuenta(cliente);
		banco.depositar(300, origen);

		assertTrue(banco.transferir(origen, destino, 100));
		assertEquals(200.0, origen.getSaldoActual(), 0.0001);
		assertEquals(100.0, destino.getSaldoActual(), 0.0001);
	}

	@Test
	public void testTransferirSinFondos() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("1", "Ana", "López");
		Cuenta origen = banco.crearCuenta(cliente);
		Cuenta destino = banco.crearCuenta(cliente);
		banco.depositar(50, origen);

		assertFalse(banco.transferir(origen, destino, 200));
		assertEquals(50.0, origen.getSaldoActual(), 0.0001);
		assertEquals(0.0, destino.getSaldoActual(), 0.0001);
	}
}
