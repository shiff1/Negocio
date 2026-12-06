package com.Krakedev.financiero.servicios;

import com.Krakedev.financiero.entidades.Cliente;
import com.Krakedev.financiero.entidades.Cuenta;

public class Banco {
	private int ultimoCodigo = 1000;

	public Banco() {
	}

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}

	public Cuenta crearCuenta(Cliente cliente) {
		String codigoStr = ultimoCodigo + "";
		ultimoCodigo = ultimoCodigo + 1;
		Cuenta cuenta = new Cuenta(codigoStr);
		cuenta.setPropietario(cliente);
		cuenta.setTipo("A");
		return cuenta;
	}

	public boolean depositar(double monto, Cuenta cuenta) {
		if (monto > 0) {
			cuenta.setSaldoActual(cuenta.getSaldoActual() + monto);
			return true;
		}
		return false;
	}

	public boolean retirar(double monto, Cuenta cuenta) {
		if (monto > 0 && monto <= cuenta.getSaldoActual()) {
			cuenta.setSaldoActual(cuenta.getSaldoActual() - monto);
			return true;
		}
		return false;
	}

	public boolean transferir(Cuenta origen, Cuenta destino, double monto) {
		boolean retiroOk = retirar(monto, origen);
		if (retiroOk) {
			boolean depositoOk = depositar(monto, destino);
			if (depositoOk) {
				return true;
			} else {
				origen.setSaldoActual(origen.getSaldoActual() + monto);
				return false;
			}
		}
		return false;
	}
}
