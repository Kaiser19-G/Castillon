// Generado automáticamente desde el esquema de CASTILLONV2.
export const entities = [
  {
    "key": "area",
    "table": "AREA",
    "label": "Area",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idArea",
    "labelField": "nomarea",
    "fields": [
      {
        "name": "nomarea",
        "label": "Nomarea",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "banco",
    "table": "BANCO",
    "label": "Banco",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idBanco",
    "labelField": "nombanco",
    "fields": [
      {
        "name": "nombanco",
        "label": "Nombanco",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "boleta",
    "table": "BOLETA",
    "label": "Boleta",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idBoleta",
    "labelField": "numero",
    "fields": [
      {
        "name": "idVentas",
        "label": "Idventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "fechaemision",
        "label": "Fechaemision",
        "type": "datetime",
        "required": false,
        "fk": null
      },
      {
        "name": "numero",
        "label": "Numero",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "serie",
        "label": "Serie",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "cargo",
    "table": "CARGO",
    "label": "Cargo",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idCargo",
    "labelField": "nomcargo",
    "fields": [
      {
        "name": "nomcargo",
        "label": "Nomcargo",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "categoria",
    "table": "CATEGORIA",
    "label": "Categoria",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idCategoria",
    "labelField": "nomcategoria",
    "fields": [
      {
        "name": "nomcategoria",
        "label": "Nomcategoria",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "cliente",
    "table": "CLIENTE",
    "label": "Cliente",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idCliente",
    "labelField": "idCliente",
    "fields": [
      {
        "name": "idPersona",
        "label": "Idpersona",
        "type": "number",
        "required": false,
        "fk": {
          "key": "persona",
          "labelField": "nombres"
        }
      },
      {
        "name": "idEmpresa",
        "label": "Idempresa",
        "type": "number",
        "required": false,
        "fk": {
          "key": "empresa",
          "labelField": "razonSocial"
        }
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "contrato",
    "table": "CONTRATO",
    "label": "Contrato",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idContrato",
    "labelField": "nomcontrato",
    "fields": [
      {
        "name": "nomcontrato",
        "label": "Nomcontrato",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "departamento",
    "table": "DEPARTAMENTO",
    "label": "Departamento",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idDepartamento",
    "labelField": "nomdepartamento",
    "fields": [
      {
        "name": "nomdepartamento",
        "label": "Nomdepartamento",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "detalle-pedido",
    "table": "DETALLE_PEDIDO",
    "label": "Detalle Pedido",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idDetallePedido",
    "labelField": "idDetallePedido",
    "fields": [
      {
        "name": "idPedido",
        "label": "Idpedido",
        "type": "number",
        "required": false,
        "fk": {
          "key": "pedidos",
          "labelField": "idPedido"
        }
      },
      {
        "name": "idProducto",
        "label": "Idproducto",
        "type": "number",
        "required": false,
        "fk": {
          "key": "producto",
          "labelField": "nomproducto"
        }
      },
      {
        "name": "idArea",
        "label": "Idarea",
        "type": "number",
        "required": false,
        "fk": {
          "key": "area",
          "labelField": "nomarea"
        }
      },
      {
        "name": "idUsuario",
        "label": "Idusuario",
        "type": "number",
        "required": false,
        "fk": {
          "key": "usuario",
          "labelField": "logeo"
        }
      },
      {
        "name": "cantidad",
        "label": "Cantidad",
        "type": "number",
        "required": false,
        "fk": null
      },
      {
        "name": "precio",
        "label": "Precio",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "deuda-generada",
    "table": "DEUDA_GENERADA",
    "label": "Deuda Generada",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idDeudaGenerada",
    "labelField": "descripcion",
    "fields": [
      {
        "name": "idVentas",
        "label": "Idventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "descripcion",
        "label": "Descripcion",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "distrito",
    "table": "DISTRITO",
    "label": "Distrito",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idDistrito",
    "labelField": "nomdistrito",
    "fields": [
      {
        "name": "idProvincia",
        "label": "Idprovincia",
        "type": "number",
        "required": false,
        "fk": {
          "key": "provincia",
          "labelField": "nomprovincia"
        }
      },
      {
        "name": "nomdistrito",
        "label": "Nomdistrito",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "egreso",
    "table": "EGRESO",
    "label": "Egreso",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idEgreso",
    "labelField": "detalle",
    "fields": [
      {
        "name": "idVentas",
        "label": "Idventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "numrecibo",
        "label": "Numrecibo",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "detalle",
        "label": "Detalle",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "total",
        "label": "Total",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "empleado",
    "table": "EMPLEADO",
    "label": "Empleado",
    "group": "Administrativo",
    "hasPhoto": false,
    "idField": "idEmpleado",
    "labelField": "turno",
    "fields": [
      {
        "name": "idPersona",
        "label": "Idpersona",
        "type": "number",
        "required": false,
        "fk": {
          "key": "persona",
          "labelField": "nombres"
        }
      },
      {
        "name": "idContrato",
        "label": "Idcontrato",
        "type": "number",
        "required": false,
        "fk": {
          "key": "contrato",
          "labelField": "nomcontrato"
        }
      },
      {
        "name": "idCargo",
        "label": "Idcargo",
        "type": "number",
        "required": false,
        "fk": {
          "key": "cargo",
          "labelField": "nomcargo"
        }
      },
      {
        "name": "salario",
        "label": "Salario",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "turno",
        "label": "Turno",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "empresa",
    "table": "EMPRESA",
    "label": "Empresa",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idEmpresa",
    "labelField": "razonSocial",
    "fields": [
      {
        "name": "ruc",
        "label": "Ruc",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "razonSocial",
        "label": "Razon Social",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "direccion",
        "label": "Direccion",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "telefono",
        "label": "Telefono",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "fotoUrl",
        "label": "Foto Url",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "factura",
    "table": "FACTURA",
    "label": "Factura",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idFactura",
    "labelField": "numero",
    "fields": [
      {
        "name": "idVentas",
        "label": "Idventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "fechaemision",
        "label": "Fechaemision",
        "type": "datetime",
        "required": false,
        "fk": null
      },
      {
        "name": "numero",
        "label": "Numero",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "serie",
        "label": "Serie",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "ingreso",
    "table": "INGRESO",
    "label": "Ingreso",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idIngreso",
    "labelField": "idIngreso",
    "fields": [
      {
        "name": "idDeudaGenerada",
        "label": "Iddeuda Generada",
        "type": "number",
        "required": false,
        "fk": {
          "key": "deuda-generada",
          "labelField": "descripcion"
        }
      },
      {
        "name": "idBanco",
        "label": "Idbanco",
        "type": "number",
        "required": false,
        "fk": {
          "key": "banco",
          "labelField": "nombanco"
        }
      },
      {
        "name": "fechapago",
        "label": "Fechapago",
        "type": "date",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "mesas",
    "table": "MESAS",
    "label": "Mesas",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idMesa",
    "labelField": "numpiso",
    "fields": [
      {
        "name": "numpiso",
        "label": "Numpiso",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "nunmesa",
        "label": "Nunmesa",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "metodo-pago",
    "table": "METODO_PAGO",
    "label": "Metodo Pago",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idMetodoPago",
    "labelField": "nommetodo",
    "fields": [
      {
        "name": "nommetodo",
        "label": "Nommetodo",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "pedidos",
    "table": "PEDIDOS",
    "label": "Pedidos",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idPedido",
    "labelField": "idPedido",
    "fields": [
      {
        "name": "idMesa",
        "label": "Idmesa",
        "type": "number",
        "required": false,
        "fk": {
          "key": "mesas",
          "labelField": "numpiso"
        }
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "date",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "persona",
    "table": "PERSONA",
    "label": "Persona",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idPersona",
    "labelField": "nombres",
    "fields": [
      {
        "name": "idDistrito",
        "label": "Iddistrito",
        "type": "number",
        "required": false,
        "fk": {
          "key": "distrito",
          "labelField": "nomdistrito"
        }
      },
      {
        "name": "nombres",
        "label": "Nombres",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "apepaterno",
        "label": "Apepaterno",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "apematerno",
        "label": "Apematerno",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estCivil",
        "label": "Est Civil",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "dni",
        "label": "Dni",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "direccion",
        "label": "Direccion",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "celular",
        "label": "Celular",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "fecnac",
        "label": "Fecnac",
        "type": "date",
        "required": false,
        "fk": null
      },
      {
        "name": "correo",
        "label": "Correo",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "fotoUrl",
        "label": "Foto Url",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "producto",
    "table": "PRODUCTO",
    "label": "Producto",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idProducto",
    "labelField": "nomproducto",
    "fields": [
      {
        "name": "idCategoria",
        "label": "Idcategoria",
        "type": "number",
        "required": false,
        "fk": {
          "key": "categoria",
          "labelField": "nomcategoria"
        }
      },
      {
        "name": "nomproducto",
        "label": "Nomproducto",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "descripcion",
        "label": "Descripcion",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "precio",
        "label": "Precio",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "marca",
        "label": "Marca",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "fotoUrl",
        "label": "Foto Url",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "provincia",
    "table": "PROVINCIA",
    "label": "Provincia",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idProvincia",
    "labelField": "nomprovincia",
    "fields": [
      {
        "name": "idDepartamento",
        "label": "Iddepartamento",
        "type": "number",
        "required": false,
        "fk": {
          "key": "departamento",
          "labelField": "nomdepartamento"
        }
      },
      {
        "name": "nomprovincia",
        "label": "Nomprovincia",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "tipo-usuario",
    "table": "TIPO_USUARIO",
    "label": "Tipo Usuario",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idTipoUsuario",
    "labelField": "nomusuario",
    "fields": [
      {
        "name": "nomusuario",
        "label": "Nomusuario",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "usuario",
    "table": "USUARIO",
    "label": "Usuario",
    "group": "Administrativo",
    "hasPhoto": false,
    "idField": "idUsuario",
    "labelField": "logeo",
    "fields": [
      {
        "name": "idEmpleado",
        "label": "Idempleado",
        "type": "number",
        "required": false,
        "fk": {
          "key": "empleado",
          "labelField": "turno"
        }
      },
      {
        "name": "idTipoUsuario",
        "label": "Idtipo Usuario",
        "type": "number",
        "required": false,
        "fk": {
          "key": "tipo-usuario",
          "labelField": "nomusuario"
        }
      },
      {
        "name": "logeo",
        "label": "Logeo",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "clave",
        "label": "Clave",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "fotoUrl",
        "label": "Foto Url",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  },
  {
    "key": "ventas",
    "table": "VENTAS",
    "label": "Ventas",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idVentas",
    "labelField": "documento",
    "fields": [
      {
        "name": "idCliente",
        "label": "Idcliente",
        "type": "number",
        "required": false,
        "fk": {
          "key": "cliente",
          "labelField": "idCliente"
        }
      },
      {
        "name": "idMetodoPago",
        "label": "Idmetodo Pago",
        "type": "number",
        "required": false,
        "fk": {
          "key": "metodo-pago",
          "labelField": "nommetodo"
        }
      },
      {
        "name": "idPedido",
        "label": "Idpedido",
        "type": "number",
        "required": false,
        "fk": {
          "key": "pedidos",
          "labelField": "idPedido"
        }
      },
      {
        "name": "idUsuario",
        "label": "Idusuario",
        "type": "number",
        "required": false,
        "fk": {
          "key": "usuario",
          "labelField": "logeo"
        }
      },
      {
        "name": "fechaventa",
        "label": "Fechaventa",
        "type": "date",
        "required": false,
        "fk": null
      },
      {
        "name": "documento",
        "label": "Documento",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "montototal",
        "label": "Montototal",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "descuento",
        "label": "Descuento",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "subtototal",
        "label": "Subtototal",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "igv",
        "label": "Igv",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "totalpagar",
        "label": "Totalpagar",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null
      }
    ]
  }
];

export const entityByKey = Object.fromEntries(entities.map((entity) => [entity.key, entity]));
export const groups = ["Maestros","Comercial","Administrativo"];
