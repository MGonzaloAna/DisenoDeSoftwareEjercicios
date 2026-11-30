package Observer.Ejercicio20;

import java.util.ArrayList;
import java.util.List;

interface ObservadorRegulatorio {
    String getNombre();
    void auditarRiesgo(String cuentaId, String nivelRiesgo) throws Exception;
}

class CuentaCorporativa {
    private String idCuenta;
    private List<ObservadorRegulatorio> auditores = new ArrayList<>();

    public CuentaCorporativa(String idCuenta) { this.idCuenta = idCuenta; }

    public void agregarAuditor(ObservadorRegulatorio auditor) { auditores.add(auditor); }

    public void cambiarNivelRiesgo(String nuevoNivel) {
        System.out.println("\n🏦 [BANCO] Modificando riesgo de cuenta " + idCuenta + " a: " + nuevoNivel);
        
        for (ObservadorRegulatorio auditor : auditores) {
            try {
                auditor.auditarRiesgo(idCuenta, nuevoNivel);
                System.out.println("  ↳ [AUDITORÍA OK] " + auditor.getNombre() + " procesó con éxito.");
            } catch (Exception e) {
                System.out.println("  ↳ [AUDITORÍA FALLO] " + auditor.getNombre() + " reportó incidencia: " + e.getMessage());
            }
        }
    }
}

class ModuloLavadoDinero implements ObservadorRegulatorio {
    @Override public String getNombre() { return "Prevención Lavado Dinero (AML)"; }
    @Override
    public void auditarRiesgo(String cuentaId, String nivelRiesgo) {
    }
}

class ModuloOrganismoInternacional implements ObservadorRegulatorio {
    @Override public String getNombre() { return "Enlace Internacional Regulación"; }
    @Override
    public void auditarRiesgo(String cuentaId, String nivelRiesgo) throws Exception {
        throw new Exception("Timeout de conexión remota con servidor externo");
    }
}

public class Main {
    public static void main(String[] args) {
        CuentaCorporativa cuenta = new CuentaCorporativa("CTA-998822");
        cuenta.agregarAuditor(new ModuloLavadoDinero());
        cuenta.agregarAuditor(new ModuloOrganismoInternacional());

        cuenta.cambiarNivelRiesgo("RIESGO ALTO");
    }
}
