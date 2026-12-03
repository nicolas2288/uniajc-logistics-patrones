package modelo;

import estado.EstadoPedido;
import estado.EstadoPendiente;
import envio.EstrategiaEnvio;
import envio.EnvioEstandar;
import observador.ObservadorPedido;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String id;
    private double montoBase;
    private double costoEnvio;
    private double descuento;
    private String direccion;
    
    // Datos para las validaciones (Chain of Responsibility)
    private boolean tieneStock;
    private boolean esFraude;
    private boolean tieneCobertura;
    private boolean validado;

    // Patrón State (Estado actual sin if/else)
    private EstadoPedido estadoActual;

    // Patrón Strategy (Estrategia de envío intercambiables)
    private EstrategiaEnvio estrategiaEnvio;

    // Patrón Observer (Lista de módulos suscritos)
    private List<ObservadorPedido> observadores;

    public Pedido(String id, double montoBase, String direccion, boolean tieneStock, boolean esFraude, boolean tieneCobertura) {
        this.id = id;
        this.montoBase = montoBase;
        this.direccion = direccion;
        this.tieneStock = tieneStock;
        this.esFraude = esFraude;
        this.tieneCobertura = tieneCobertura;
        this.validado = false;
        this.descuento = 0.0;
        this.observadores = new ArrayList<>();
        
        // Inicia en estado Pendiente y con envío Estándar por defecto
        this.estadoActual = new EstadoPendiente();
        this.estrategiaEnvio = new EnvioEstandar();
        this.costoEnvio = this.estrategiaEnvio.calcularCosto(this);
    }

    // --- Métodos del Patrón Observer ---
    public void agregarObservador(ObservadorPedido observador) {
        observadores.add(observador);
    }

    public void notificarObservadores(String evento) {
        for (ObservadorPedido obs : observadores) {
            obs.actualizar(this, evento);
        }
    }

    // --- Métodos del Patrón State (Delegan al estado actual) ---
    public void setEstado(EstadoPedido nuevoEstado) {
        this.estadoActual = nuevoEstado;
        notificarObservadores("Cambio de estado a: " + nuevoEstado.getNombreEstado());
    }

    public void pagar() {
        estadoActual.pagar(this);
    }

    public void preparar() {
        estadoActual.preparar(this);
    }

    public void enviar() {
        estadoActual.enviar(this);
    }

    public void entregar() {
        estadoActual.entregar(this);
    }

    public void cancelar() {
        estadoActual.cancelar(this);
    }

    // --- Métodos del Patrón Strategy ---
    public void setEstrategiaEnvio(EstrategiaEnvio nuevaEstrategia) {
        this.estrategiaEnvio = nuevaEstrategia;
        this.costoEnvio = nuevaEstrategia.calcularCosto(this);
    }

    public double calcularTotal() {
        return (montoBase - descuento) + costoEnvio;
    }

    // --- Getters y Setters ---
    public String getId() { return id; }
    public double getMontoBase() { return montoBase; }
    public double getCostoEnvio() { return costoEnvio; }
    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public boolean isTieneStock() { return tieneStock; }
    public boolean isEsFraude() { return esFraude; }
    public boolean isTieneCobertura() { return tieneCobertura; }
    public boolean isValidado() { return validado; }
    public void setValidado(boolean validado) { this.validado = validado; }
    public EstadoPedido getEstadoActual() { return estadoActual; }
}

