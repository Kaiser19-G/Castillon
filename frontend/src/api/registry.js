// Generado automáticamente desde el esquema de CASTILLONV2.
export const entities = [
  {
    "key": "area",
    "table": "AREA",
    "label": "Área",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idArea",
    "labelField": "nomarea",
    "fields": [
      {
        "name": "nomarea",
        "label": "Área",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Banco",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Ventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "fechaemision",
        "label": "Fecha de emisión",
        "type": "datetime",
        "required": false,
        "fk": null
      },
      {
        "name": "numero",
        "label": "Número",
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
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Cargo",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ]
  },
  {
    "key": "categoria",
    "table": "CATEGORIA",
    "label": "Categoría",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idCategoria",
    "labelField": "nomcategoria",
    "fields": [
      {
        "name": "nomcategoria",
        "label": "Categoría",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
    "labelField": "nombreCliente",
    "fields": [
      {
        "name": "nombreCliente",
        "label": "Cliente",
        "type": "string",
        "required": false,
        "fk": null,
        "listOnly": true
      },
      {
        "name": "tipoCliente",
        "label": "Tipo",
        "type": "string",
        "required": false,
        "fk": null,
        "listOnly": true
      },
      {
        "name": "documentoCliente",
        "label": "DNI / RUC",
        "type": "string",
        "required": false,
        "fk": null,
        "listOnly": true
      },
      {
        "name": "idPersona",
        "label": "Persona",
        "type": "number",
        "required": false,
        "fk": {
          "key": "persona",
          "labelField": "nombreCompleto"
        },
        "listHidden": true
      },
      {
        "name": "idEmpresa",
        "label": "Empresa",
        "type": "number",
        "required": false,
        "fk": {
          "key": "empresa",
          "labelField": "razonSocial"
        },
        "listHidden": true
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ],
    "customForm": "cliente",
    "note": "Para registrar un cliente se ingresan los datos de la persona o la empresa; la base de datos crea el cliente automáticamente (trigger TR_PERSONA_CLIENTE / TR_EMPRESA_CLIENTE)."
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
        "label": "Contrato",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Departamento",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ]
  },
  {
    "key": "detalle-pedido",
    "table": "DETALLE_PEDIDO",
    "label": "Detalle de pedido",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idDetallePedido",
    "labelField": "idDetallePedido",
    "fields": [
      {
        "name": "idPedido",
        "label": "Pedido",
        "type": "number",
        "required": true,
        "fk": {
          "key": "pedidos",
          "labelField": "descripcion"
        }
      },
      {
        "name": "idProducto",
        "label": "Producto",
        "type": "number",
        "required": true,
        "fk": {
          "key": "producto",
          "labelField": "nomproducto"
        }
      },
      {
        "name": "idArea",
        "label": "Área",
        "type": "number",
        "required": false,
        "fk": {
          "key": "area",
          "labelField": "nomarea"
        }
      },
      {
        "name": "idUsuario",
        "label": "Usuario",
        "type": "number",
        "required": false,
        "fk": {
          "key": "usuario",
          "labelField": "logeo"
        },
        "helper": "Vacío = usuario que inicia sesión"
      },
      {
        "name": "cantidad",
        "label": "Cantidad",
        "type": "number",
        "required": true,
        "fk": null,
        "defaultValue": 1
      },
      {
        "name": "precio",
        "label": "Precio (S/)",
        "type": "decimal",
        "required": false,
        "fk": null,
        "helper": "Vacío = precio del producto"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ]
  },
  {
    "key": "deuda-generada",
    "table": "DEUDA_GENERADA",
    "label": "Deuda generada",
    "group": "Comercial",
    "hasPhoto": false,
    "idField": "idDeudaGenerada",
    "labelField": "descripcion",
    "fields": [
      {
        "name": "idVentas",
        "label": "Ventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Provincia",
        "type": "number",
        "required": false,
        "fk": {
          "key": "provincia",
          "labelField": "nomprovincia"
        }
      },
      {
        "name": "nomdistrito",
        "label": "Distrito",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Ventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "numrecibo",
        "label": "N° recibo",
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
        "label": "Total (S/)",
        "type": "decimal",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
    "labelField": "nombreEmpleado",
    "fields": [
      {
        "name": "nombreEmpleado",
        "label": "Empleado",
        "type": "string",
        "required": false,
        "fk": null,
        "listOnly": true
      },
      {
        "name": "idPersona",
        "label": "Persona",
        "type": "number",
        "required": true,
        "fk": {
          "key": "persona",
          "labelField": "nombreCompleto"
        }
      },
      {
        "name": "idContrato",
        "label": "Contrato",
        "type": "number",
        "required": false,
        "fk": {
          "key": "contrato",
          "labelField": "nomcontrato"
        }
      },
      {
        "name": "idCargo",
        "label": "Cargo",
        "type": "number",
        "required": true,
        "fk": {
          "key": "cargo",
          "labelField": "nomcargo"
        }
      },
      {
        "name": "salario",
        "label": "Salario (S/)",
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
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "RUC",
        "type": "string",
        "required": true,
        "fk": null,
        "pattern": "^\\d{11}$",
        "patternMessage": "El RUC tiene 11 dígitos"
      },
      {
        "name": "razonSocial",
        "label": "Razón social",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "direccion",
        "label": "Dirección",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "telefono",
        "label": "Teléfono",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      },
      {
        "name": "fotoUrl",
        "label": "Foto Url",
        "type": "string",
        "required": false,
        "fk": null
      }
    ],
    "note": "Al registrar una empresa, la base de datos también la registra como cliente (trigger TR_EMPRESA_CLIENTE)."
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
        "label": "Ventas",
        "type": "number",
        "required": false,
        "fk": {
          "key": "ventas",
          "labelField": "documento"
        }
      },
      {
        "name": "fechaemision",
        "label": "Fecha de emisión",
        "type": "datetime",
        "required": false,
        "fk": null
      },
      {
        "name": "numero",
        "label": "Número",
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
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Deuda generada",
        "type": "number",
        "required": false,
        "fk": {
          "key": "deuda-generada",
          "labelField": "descripcion"
        }
      },
      {
        "name": "idBanco",
        "label": "Banco",
        "type": "number",
        "required": false,
        "fk": {
          "key": "banco",
          "labelField": "nombanco"
        }
      },
      {
        "name": "fechapago",
        "label": "Fecha de pago",
        "type": "date",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
    "labelField": "descripcion",
    "fields": [
      {
        "name": "numpiso",
        "label": "N° piso",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "nunmesa",
        "label": "N° mesa",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ]
  },
  {
    "key": "metodo-pago",
    "table": "METODO_PAGO",
    "label": "Método de pago",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idMetodoPago",
    "labelField": "nommetodo",
    "fields": [
      {
        "name": "nommetodo",
        "label": "Método de pago",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
    "labelField": "descripcion",
    "fields": [
      {
        "name": "idMesa",
        "label": "Mesas",
        "type": "number",
        "required": true,
        "fk": {
          "key": "mesas",
          "labelField": "descripcion"
        }
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "date",
        "required": false,
        "fk": null,
        "helper": "Vacío = hoy"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
    "labelField": "nombreCompleto",
    "fields": [
      {
        "name": "nombreCompleto",
        "label": "Nombre completo",
        "type": "string",
        "required": false,
        "fk": null,
        "listOnly": true
      },
      {
        "name": "idDistrito",
        "label": "Distrito",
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
        "required": true,
        "fk": null
      },
      {
        "name": "apepaterno",
        "label": "Apellido paterno",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "apematerno",
        "label": "Apellido materno",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estCivil",
        "label": "Estado civil",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "SO",
            "label": "Soltero(a)"
          },
          {
            "value": "CA",
            "label": "Casado(a)"
          },
          {
            "value": "VI",
            "label": "Viudo(a)"
          },
          {
            "value": "DI",
            "label": "Divorciado(a)"
          }
        ]
      },
      {
        "name": "dni",
        "label": "DNI",
        "type": "string",
        "required": true,
        "fk": null,
        "pattern": "^\\d{8}$",
        "patternMessage": "El DNI tiene 8 dígitos"
      },
      {
        "name": "direccion",
        "label": "Dirección",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "celular",
        "label": "Celular (9 dígitos)",
        "type": "string",
        "required": false,
        "fk": null,
        "pattern": "^\\d{9}$",
        "patternMessage": "El celular tiene 9 dígitos"
      },
      {
        "name": "fecnac",
        "label": "Fecha de nacimiento",
        "type": "date",
        "required": false,
        "fk": null
      },
      {
        "name": "correo",
        "label": "Correo",
        "type": "string",
        "required": false,
        "fk": null,
        "pattern": "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$",
        "patternMessage": "Correo no válido"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      },
      {
        "name": "fotoUrl",
        "label": "Foto Url",
        "type": "string",
        "required": false,
        "fk": null
      }
    ],
    "note": "Al registrar una persona, la base de datos también la registra como cliente (trigger TR_PERSONA_CLIENTE). Para un cliente nuevo puedes usar directamente Comercial › Cliente."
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
        "label": "Categoría",
        "type": "number",
        "required": true,
        "fk": {
          "key": "categoria",
          "labelField": "nomcategoria"
        }
      },
      {
        "name": "nomproducto",
        "label": "Producto",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "precio",
        "label": "Precio (S/)",
        "type": "decimal",
        "required": true,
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
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Departamento",
        "type": "number",
        "required": false,
        "fk": {
          "key": "departamento",
          "labelField": "nomdepartamento"
        }
      },
      {
        "name": "nomprovincia",
        "label": "Provincia",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ]
  },
  {
    "key": "tipo-usuario",
    "table": "TIPO_USUARIO",
    "label": "Tipo de usuario",
    "group": "Maestros",
    "hasPhoto": false,
    "idField": "idTipoUsuario",
    "labelField": "nomusuario",
    "fields": [
      {
        "name": "nomusuario",
        "label": "Tipo de usuario",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Empleado",
        "type": "number",
        "required": true,
        "fk": {
          "key": "empleado",
          "labelField": "nombreEmpleado"
        }
      },
      {
        "name": "idTipoUsuario",
        "label": "Tipo de usuario",
        "type": "number",
        "required": true,
        "fk": {
          "key": "tipo-usuario",
          "labelField": "nomusuario"
        }
      },
      {
        "name": "logeo",
        "label": "Usuario (login)",
        "type": "string",
        "required": true,
        "fk": null
      },
      {
        "name": "clave",
        "label": "Clave (máx. 5)",
        "type": "string",
        "required": false,
        "fk": null
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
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
        "label": "Cliente",
        "type": "number",
        "required": true,
        "fk": {
          "key": "cliente",
          "labelField": "nombreCliente"
        }
      },
      {
        "name": "idMetodoPago",
        "label": "Método de pago",
        "type": "number",
        "required": true,
        "fk": {
          "key": "metodo-pago",
          "labelField": "nommetodo"
        }
      },
      {
        "name": "idPedido",
        "label": "Pedido",
        "type": "number",
        "required": true,
        "fk": {
          "key": "pedidos",
          "labelField": "descripcion"
        }
      },
      {
        "name": "idUsuario",
        "label": "Usuario",
        "type": "number",
        "required": false,
        "fk": {
          "key": "usuario",
          "labelField": "logeo"
        },
        "helper": "Vacío = usuario que inicia sesión"
      },
      {
        "name": "fechaventa",
        "label": "Fecha de venta",
        "type": "date",
        "required": false,
        "fk": null,
        "helper": "Vacío = hoy"
      },
      {
        "name": "documento",
        "label": "Comprobante",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "B",
            "label": "Boleta"
          },
          {
            "value": "F",
            "label": "Factura"
          }
        ],
        "defaultValue": "B"
      },
      {
        "name": "montototal",
        "label": "Monto total (S/)",
        "type": "decimal",
        "required": false,
        "fk": null,
        "readOnly": true,
        "helper": "Se calcula con el detalle del pedido"
      },
      {
        "name": "descuento",
        "label": "Descuento (S/)",
        "type": "decimal",
        "required": false,
        "fk": null,
        "defaultValue": 0
      },
      {
        "name": "subtototal",
        "label": "Subtotal (S/)",
        "type": "decimal",
        "required": false,
        "fk": null,
        "readOnly": true,
        "helper": "Se calcula con el detalle del pedido"
      },
      {
        "name": "igv",
        "label": "IGV (S/)",
        "type": "decimal",
        "required": false,
        "fk": null,
        "readOnly": true,
        "helper": "Se calcula con el detalle del pedido"
      },
      {
        "name": "totalpagar",
        "label": "Total a pagar (S/)",
        "type": "decimal",
        "required": false,
        "fk": null,
        "readOnly": true,
        "helper": "Se calcula con el detalle del pedido"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "string",
        "required": false,
        "fk": null,
        "options": [
          {
            "value": "1",
            "label": "Activo"
          },
          {
            "value": "0",
            "label": "Inactivo"
          }
        ],
        "defaultValue": "1"
      }
    ],
    "note": "Primero crea el pedido y sus líneas en Detalle de pedido. Al guardar la venta se calculan solos: monto total (suma de líneas), subtotal (monto − descuento), IGV (18% del subtotal) y total a pagar."
  }
];

export const entityByKey = Object.fromEntries(entities.map((entity) => [entity.key, entity]));
export const groups = ["Maestros","Comercial","Administrativo"];
