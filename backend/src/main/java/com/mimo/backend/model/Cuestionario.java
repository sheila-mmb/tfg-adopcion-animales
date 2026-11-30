package com.mimo.backend.model;

import com.mimo.backend.model.enums.AceptaAnimalEnfermedad;
import com.mimo.backend.model.enums.AceptaSeguimiento;
import com.mimo.backend.model.enums.AlergiasEnCasa;
import com.mimo.backend.model.enums.AranazosGato;
import com.mimo.backend.model.enums.AusenciaLarga;
import com.mimo.backend.model.enums.CambioVivienda;
import com.mimo.backend.model.enums.Castracion;
import com.mimo.backend.model.enums.CercaZonasVerdes;
import com.mimo.backend.model.enums.ConcienciaCachorro;
import com.mimo.backend.model.enums.Convivencia;
import com.mimo.backend.model.enums.ConvivientesDeAcuerdo;
import com.mimo.backend.model.enums.DestinoMudanza;
import com.mimo.backend.model.enums.EstiloVida;
import com.mimo.backend.model.enums.Finalidad;
import com.mimo.backend.model.enums.GastoImprevisto;
import com.mimo.backend.model.enums.GatoConPerros;
import com.mimo.backend.model.enums.HorasSolo;
import com.mimo.backend.model.enums.NinosConAnimales;
import com.mimo.backend.model.enums.PermitenAnimales;
import com.mimo.backend.model.enums.PerroConGatos;
import com.mimo.backend.model.enums.PlanViajes;
import com.mimo.backend.model.enums.PrimerAnimal;
import com.mimo.backend.model.enums.ProteccionVentanas;
import com.mimo.backend.model.enums.PuedeMantenerlo;
import com.mimo.backend.model.enums.RegimenVivienda;
import com.mimo.backend.model.enums.TieneOtrosAnimales;
import com.mimo.backend.model.enums.TipoVivienda;
import com.mimo.backend.model.enums.ValladoJardin;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "cuestionario")
public class Cuestionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuestionario")
    private Long idCuestionario;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion", nullable = false)
    private LocalDateTime fechaActualizacion;
    // La rellena Hibernate al crear y al modificar (@UpdateTimestamp).
    // El trigger de Postgres (trg_cuestionario_fecha_actualizacion) hace lo mismo en cada UPDATE y no estorba.

    // Todas las preguntas son obligatorias (NOT NULL). Cada respuesta es un enum guardado como texto
    // (EnumType.STRING), con el mismo nombre en MAYUSCULAS que el CHECK de la tabla.

    @Enumerated(EnumType.STRING)
    @Column(name = "regimen_vivienda", nullable = false, length = 40)
    private RegimenVivienda regimenVivienda;

    @Enumerated(EnumType.STRING)
    @Column(name = "permiten_animales", nullable = false, length = 40)
    private PermitenAnimales permitenAnimales;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_vivienda", nullable = false, length = 40)
    private TipoVivienda tipoVivienda;

    @Enumerated(EnumType.STRING)
    @Column(name = "vallado_jardin", nullable = false, length = 40)
    private ValladoJardin valladoJardin;

    @Enumerated(EnumType.STRING)
    @Column(name = "cambio_vivienda", nullable = false, length = 40)
    private CambioVivienda cambioVivienda;

    @Enumerated(EnumType.STRING)
    @Column(name = "destino_mudanza", nullable = false, length = 40)
    private DestinoMudanza destinoMudanza;

    @Enumerated(EnumType.STRING)
    @Column(name = "convivencia", nullable = false, length = 40)
    private Convivencia convivencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "convivientes_de_acuerdo", nullable = false, length = 40)
    private ConvivientesDeAcuerdo convivientesDeAcuerdo;

    @Enumerated(EnumType.STRING)
    @Column(name = "ninos_con_animales", nullable = false, length = 40)
    private NinosConAnimales ninosConAnimales;

    @Enumerated(EnumType.STRING)
    @Column(name = "alergias_en_casa", nullable = false, length = 40)
    private AlergiasEnCasa alergiasEnCasa;

    @Enumerated(EnumType.STRING)
    @Column(name = "horas_solo", nullable = false, length = 40)
    private HorasSolo horasSolo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estilo_vida", nullable = false, length = 40)
    private EstiloVida estiloVida;

    @Enumerated(EnumType.STRING)
    @Column(name = "plan_viajes", nullable = false, length = 40)
    private PlanViajes planViajes;

    @Enumerated(EnumType.STRING)
    @Column(name = "ausencia_larga", nullable = false, length = 40)
    private AusenciaLarga ausenciaLarga;

    @Enumerated(EnumType.STRING)
    @Column(name = "cerca_zonas_verdes", nullable = false, length = 40)
    private CercaZonasVerdes cercaZonasVerdes;

    @Enumerated(EnumType.STRING)
    @Column(name = "primer_animal", nullable = false, length = 40)
    private PrimerAnimal primerAnimal;

    @Enumerated(EnumType.STRING)
    @Column(name = "tiene_otros_animales", nullable = false, length = 40)
    private TieneOtrosAnimales tieneOtrosAnimales;

    @Enumerated(EnumType.STRING)
    @Column(name = "perro_con_gatos", nullable = false, length = 40)
    private PerroConGatos perroConGatos;

    @Enumerated(EnumType.STRING)
    @Column(name = "gato_con_perros", nullable = false, length = 40)
    private GatoConPerros gatoConPerros;

    @Enumerated(EnumType.STRING)
    @Column(name = "puede_mantenerlo", nullable = false, length = 40)
    private PuedeMantenerlo puedeMantenerlo;

    @Enumerated(EnumType.STRING)
    @Column(name = "gasto_imprevisto", nullable = false, length = 40)
    private GastoImprevisto gastoImprevisto;

    @Enumerated(EnumType.STRING)
    @Column(name = "acepta_animal_enfermedad", nullable = false, length = 40)
    private AceptaAnimalEnfermedad aceptaAnimalEnfermedad;

    @Enumerated(EnumType.STRING)
    @Column(name = "acepta_seguimiento", nullable = false, length = 40)
    private AceptaSeguimiento aceptaSeguimiento;

    @Enumerated(EnumType.STRING)
    @Column(name = "castracion", nullable = false, length = 40)
    private Castracion castracion;

    @Enumerated(EnumType.STRING)
    @Column(name = "finalidad", nullable = false, length = 40)
    private Finalidad finalidad;

    @Enumerated(EnumType.STRING)
    @Column(name = "conciencia_cachorro", nullable = false, length = 40)
    private ConcienciaCachorro concienciaCachorro;

    @Enumerated(EnumType.STRING)
    @Column(name = "aranazos_gato", nullable = false, length = 40)
    private AranazosGato aranazosGato;

    @Enumerated(EnumType.STRING)
    @Column(name = "proteccion_ventanas", nullable = false, length = 40)
    private ProteccionVentanas proteccionVentanas;

    @Column(name = "motivo_adopcion", nullable = false, columnDefinition = "TEXT")
    private String motivoAdopcion;
    // Texto libre (maximo ~1000 caracteres; eso se valida en la API, no en la tabla).

    public Cuestionario() {
    }

    public Long getIdCuestionario() {
        return idCuestionario;
    }

    public void setIdCuestionario(Long idCuestionario) {
        this.idCuestionario = idCuestionario;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public RegimenVivienda getRegimenVivienda() {
        return regimenVivienda;
    }

    public void setRegimenVivienda(RegimenVivienda regimenVivienda) {
        this.regimenVivienda = regimenVivienda;
    }

    public PermitenAnimales getPermitenAnimales() {
        return permitenAnimales;
    }

    public void setPermitenAnimales(PermitenAnimales permitenAnimales) {
        this.permitenAnimales = permitenAnimales;
    }

    public TipoVivienda getTipoVivienda() {
        return tipoVivienda;
    }

    public void setTipoVivienda(TipoVivienda tipoVivienda) {
        this.tipoVivienda = tipoVivienda;
    }

    public ValladoJardin getValladoJardin() {
        return valladoJardin;
    }

    public void setValladoJardin(ValladoJardin valladoJardin) {
        this.valladoJardin = valladoJardin;
    }

    public CambioVivienda getCambioVivienda() {
        return cambioVivienda;
    }

    public void setCambioVivienda(CambioVivienda cambioVivienda) {
        this.cambioVivienda = cambioVivienda;
    }

    public DestinoMudanza getDestinoMudanza() {
        return destinoMudanza;
    }

    public void setDestinoMudanza(DestinoMudanza destinoMudanza) {
        this.destinoMudanza = destinoMudanza;
    }

    public Convivencia getConvivencia() {
        return convivencia;
    }

    public void setConvivencia(Convivencia convivencia) {
        this.convivencia = convivencia;
    }

    public ConvivientesDeAcuerdo getConvivientesDeAcuerdo() {
        return convivientesDeAcuerdo;
    }

    public void setConvivientesDeAcuerdo(ConvivientesDeAcuerdo convivientesDeAcuerdo) {
        this.convivientesDeAcuerdo = convivientesDeAcuerdo;
    }

    public NinosConAnimales getNinosConAnimales() {
        return ninosConAnimales;
    }

    public void setNinosConAnimales(NinosConAnimales ninosConAnimales) {
        this.ninosConAnimales = ninosConAnimales;
    }

    public AlergiasEnCasa getAlergiasEnCasa() {
        return alergiasEnCasa;
    }

    public void setAlergiasEnCasa(AlergiasEnCasa alergiasEnCasa) {
        this.alergiasEnCasa = alergiasEnCasa;
    }

    public HorasSolo getHorasSolo() {
        return horasSolo;
    }

    public void setHorasSolo(HorasSolo horasSolo) {
        this.horasSolo = horasSolo;
    }

    public EstiloVida getEstiloVida() {
        return estiloVida;
    }

    public void setEstiloVida(EstiloVida estiloVida) {
        this.estiloVida = estiloVida;
    }

    public PlanViajes getPlanViajes() {
        return planViajes;
    }

    public void setPlanViajes(PlanViajes planViajes) {
        this.planViajes = planViajes;
    }

    public AusenciaLarga getAusenciaLarga() {
        return ausenciaLarga;
    }

    public void setAusenciaLarga(AusenciaLarga ausenciaLarga) {
        this.ausenciaLarga = ausenciaLarga;
    }

    public CercaZonasVerdes getCercaZonasVerdes() {
        return cercaZonasVerdes;
    }

    public void setCercaZonasVerdes(CercaZonasVerdes cercaZonasVerdes) {
        this.cercaZonasVerdes = cercaZonasVerdes;
    }

    public PrimerAnimal getPrimerAnimal() {
        return primerAnimal;
    }

    public void setPrimerAnimal(PrimerAnimal primerAnimal) {
        this.primerAnimal = primerAnimal;
    }

    public TieneOtrosAnimales getTieneOtrosAnimales() {
        return tieneOtrosAnimales;
    }

    public void setTieneOtrosAnimales(TieneOtrosAnimales tieneOtrosAnimales) {
        this.tieneOtrosAnimales = tieneOtrosAnimales;
    }

    public PerroConGatos getPerroConGatos() {
        return perroConGatos;
    }

    public void setPerroConGatos(PerroConGatos perroConGatos) {
        this.perroConGatos = perroConGatos;
    }

    public GatoConPerros getGatoConPerros() {
        return gatoConPerros;
    }

    public void setGatoConPerros(GatoConPerros gatoConPerros) {
        this.gatoConPerros = gatoConPerros;
    }

    public PuedeMantenerlo getPuedeMantenerlo() {
        return puedeMantenerlo;
    }

    public void setPuedeMantenerlo(PuedeMantenerlo puedeMantenerlo) {
        this.puedeMantenerlo = puedeMantenerlo;
    }

    public GastoImprevisto getGastoImprevisto() {
        return gastoImprevisto;
    }

    public void setGastoImprevisto(GastoImprevisto gastoImprevisto) {
        this.gastoImprevisto = gastoImprevisto;
    }

    public AceptaAnimalEnfermedad getAceptaAnimalEnfermedad() {
        return aceptaAnimalEnfermedad;
    }

    public void setAceptaAnimalEnfermedad(AceptaAnimalEnfermedad aceptaAnimalEnfermedad) {
        this.aceptaAnimalEnfermedad = aceptaAnimalEnfermedad;
    }

    public AceptaSeguimiento getAceptaSeguimiento() {
        return aceptaSeguimiento;
    }

    public void setAceptaSeguimiento(AceptaSeguimiento aceptaSeguimiento) {
        this.aceptaSeguimiento = aceptaSeguimiento;
    }

    public Castracion getCastracion() {
        return castracion;
    }

    public void setCastracion(Castracion castracion) {
        this.castracion = castracion;
    }

    public Finalidad getFinalidad() {
        return finalidad;
    }

    public void setFinalidad(Finalidad finalidad) {
        this.finalidad = finalidad;
    }

    public ConcienciaCachorro getConcienciaCachorro() {
        return concienciaCachorro;
    }

    public void setConcienciaCachorro(ConcienciaCachorro concienciaCachorro) {
        this.concienciaCachorro = concienciaCachorro;
    }

    public AranazosGato getAranazosGato() {
        return aranazosGato;
    }

    public void setAranazosGato(AranazosGato aranazosGato) {
        this.aranazosGato = aranazosGato;
    }

    public ProteccionVentanas getProteccionVentanas() {
        return proteccionVentanas;
    }

    public void setProteccionVentanas(ProteccionVentanas proteccionVentanas) {
        this.proteccionVentanas = proteccionVentanas;
    }

    public String getMotivoAdopcion() {
        return motivoAdopcion;
    }

    public void setMotivoAdopcion(String motivoAdopcion) {
        this.motivoAdopcion = motivoAdopcion;
    }
}
