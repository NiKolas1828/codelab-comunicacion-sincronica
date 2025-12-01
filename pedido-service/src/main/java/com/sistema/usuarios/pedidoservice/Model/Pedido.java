package com.sistema.usuarios.pedidoservice.Model;

public record Pedido(String id, ProductoDTO producto, int cantidad) {}