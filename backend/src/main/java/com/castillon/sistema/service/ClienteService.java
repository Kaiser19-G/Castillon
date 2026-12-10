package com.castillon.sistema.service;

import com.castillon.sistema.common.ClienteCompleto;
import com.castillon.sistema.domain.Cliente;
import com.castillon.sistema.domain.Empresa;
import com.castillon.sistema.domain.Persona;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.ClienteRepository;
import com.castillon.sistema.repository.EmpresaRepository;
import com.castillon.sistema.repository.PersonaRepository;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * En CASTILLONV2 la tabla CLIENTE solo enlaza a PERSONA o EMPRESA y la BD ya
 * tiene triggers (TR_PERSONA_CLIENTE / TR_EMPRESA_CLIENTE) que crean el CLIENTE
 * al insertar una PERSONA o una EMPRESA. Por eso "Nuevo cliente" inserta la
 * PERSONA/EMPRESA y luego busca el CLIENTE que creo el trigger; nunca crea un
 * segundo CLIENTE para la misma persona o empresa.
 */
@Service
@Transactional(readOnly = true)
public class ClienteService {
    private final ClienteRepository repository;
    private final EmpresaRepository empresaRepository;
    private final PersonaRepository personaRepository;
    private final PersonaService personaService;
    private final EmpresaService empresaService;
    private final EntityManager entityManager;

    public ClienteService(ClienteRepository repository, EmpresaRepository empresaRepository,
                          PersonaRepository personaRepository, PersonaService personaService,
                          EmpresaService empresaService, EntityManager entityManager) {
        this.repository = repository;
        this.empresaRepository = empresaRepository;
        this.personaRepository = personaRepository;
        this.personaService = personaService;
        this.empresaService = empresaService;
        this.entityManager = entityManager;
    }

    /* ------------------------------------------------------------------ */
    /* Lectura                                                             */
    /* ------------------------------------------------------------------ */

    public List<Cliente> findAll() {
        return repository.findAll();
    }

    public Page<Cliente> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Cliente findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente", id));
    }

    /** Cliente con los datos de su persona o empresa (para el formulario de edicion). */
    public ClienteCompleto findCompleto(Integer id) {
        Cliente c = findById(id);
        Persona persona = c.getIdPersona() == null ? null : personaRepository.findById(c.getIdPersona()).orElse(null);
        Empresa empresa = c.getIdEmpresa() == null ? null : empresaRepository.findById(c.getIdEmpresa()).orElse(null);
        String tipo = persona != null ? "PERSONA" : empresa != null ? "EMPRESA" : null;
        return new ClienteCompleto(c.getIdCliente(), tipo, persona, empresa, c.getEstado());
    }

    /* ------------------------------------------------------------------ */
    /* Nuevo cliente / editar cliente con sus datos                        */
    /* ------------------------------------------------------------------ */

    @Transactional
    public Cliente crearCompleto(ClienteCompleto req) {
        String tipo = normalizarTipo(req.tipo());
        Cliente cliente;
        if ("PERSONA".equals(tipo)) {
            Persona p = req.persona();
            if (p == null) throw new IllegalArgumentException("Faltan los datos de la persona");
            exigir(p.getNombres(), "Los nombres son obligatorios");
            exigir(p.getApepaterno(), "El apellido paterno es obligatorio");
            exigir(p.getDni(), "El DNI es obligatorio");
            Persona guardada = personaService.create(p);
            repository.flush(); // ejecuta el INSERT -> dispara TR_PERSONA_CLIENTE
            cliente = repository.findFirstByIdPersonaOrderByIdClienteAsc(guardada.getIdPersona())
                    .orElseGet(() -> repository.save(nuevo(guardada.getIdPersona(), null)));
        } else {
            Empresa e = req.empresa();
            if (e == null) throw new IllegalArgumentException("Faltan los datos de la empresa");
            exigir(e.getRuc(), "El RUC es obligatorio");
            exigir(e.getRazonSocial(), "La razón social es obligatoria");
            Empresa guardada = empresaService.create(e);
            repository.flush(); // ejecuta el INSERT -> dispara TR_EMPRESA_CLIENTE
            cliente = repository.findFirstByIdEmpresaOrderByIdClienteAsc(guardada.getIdEmpresa())
                    .orElseGet(() -> repository.save(nuevo(null, guardada.getIdEmpresa())));
        }
        if (req.estado() != null && !req.estado().isBlank() && !req.estado().equals(cliente.getEstado())) {
            cliente.setEstado(req.estado());
        }
        return refrescar(cliente);
    }

    @Transactional
    public Cliente actualizarCompleto(Integer id, ClienteCompleto req) {
        Cliente cliente = findById(id);
        if (cliente.getIdPersona() != null) {
            if (req.persona() == null) throw new IllegalArgumentException("Faltan los datos de la persona");
            exigir(req.persona().getNombres(), "Los nombres son obligatorios");
            exigir(req.persona().getApepaterno(), "El apellido paterno es obligatorio");
            personaService.update(cliente.getIdPersona(), req.persona());
        } else if (cliente.getIdEmpresa() != null) {
            if (req.empresa() == null) throw new IllegalArgumentException("Faltan los datos de la empresa");
            exigir(req.empresa().getRazonSocial(), "La razón social es obligatoria");
            empresaService.update(cliente.getIdEmpresa(), req.empresa());
        }
        if (req.estado() != null && !req.estado().isBlank()) {
            cliente.setEstado(req.estado());
        }
        return refrescar(cliente);
    }

    /* ------------------------------------------------------------------ */
    /* CRUD simple (enlazar una persona/empresa que ya existe)             */
    /* ------------------------------------------------------------------ */

    @Transactional
    public Cliente create(Cliente entity) {
        validateReferences(entity, null);
        entity.setIdCliente(null);
        if (entity.getEstado() == null || entity.getEstado().isBlank()) entity.setEstado("1");
        return repository.save(entity);
    }

    @Transactional
    public Cliente update(Integer id, Cliente entity) {
        findById(id);
        validateReferences(entity, id);
        entity.setIdCliente(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
        // Si tiene ventas, SQL Server rechaza el DELETE (FK) y el handler devuelve 409.
        repository.flush();
    }

    /* ------------------------------------------------------------------ */

    /** Exactamente una de las dos (persona o empresa) y que no sea ya cliente. */
    private void validateReferences(Cliente entity, Integer idActual) {
        boolean tienePersona = entity.getIdPersona() != null;
        boolean tieneEmpresa = entity.getIdEmpresa() != null;
        if (tienePersona == tieneEmpresa) {
            throw new IllegalArgumentException("Elige una persona o una empresa (solo una)");
        }
        if (tieneEmpresa && !empresaRepository.existsById(entity.getIdEmpresa())) {
            throw new InvalidReferenceException("EMPRESA", entity.getIdEmpresa());
        }
        if (tienePersona && !personaRepository.existsById(entity.getIdPersona())) {
            throw new InvalidReferenceException("PERSONA", entity.getIdPersona());
        }
        Optional<Cliente> existente = tienePersona
                ? repository.findFirstByIdPersonaOrderByIdClienteAsc(entity.getIdPersona())
                : repository.findFirstByIdEmpresaOrderByIdClienteAsc(entity.getIdEmpresa());
        existente.filter(c -> !c.getIdCliente().equals(idActual)).ifPresent(c -> {
            throw new IllegalArgumentException((tienePersona ? "Esa persona" : "Esa empresa")
                    + " ya está registrada como cliente #" + c.getIdCliente());
        });
    }

    private Cliente refrescar(Cliente cliente) {
        repository.flush();
        entityManager.refresh(cliente); // carga nombreCliente / documentoCliente / tipoCliente
        return cliente;
    }

    private static Cliente nuevo(Integer idPersona, Integer idEmpresa) {
        Cliente c = new Cliente();
        c.setIdPersona(idPersona);
        c.setIdEmpresa(idEmpresa);
        c.setEstado("1");
        return c;
    }

    private static String normalizarTipo(String tipo) {
        String t = tipo == null ? "" : tipo.trim().toUpperCase();
        if (!t.equals("PERSONA") && !t.equals("EMPRESA")) {
            throw new IllegalArgumentException("El tipo de cliente debe ser PERSONA o EMPRESA");
        }
        return t;
    }

    private static void exigir(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException(mensaje);
    }
}
