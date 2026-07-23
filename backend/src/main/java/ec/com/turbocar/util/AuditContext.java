package ec.com.turbocar.util;

/**
 * Provee el usuario autenticado actual para los campos de auditoria.
 * Se deja como stub simple: cuando se implemente el Modulo 6 (Administracion / Seguridad)
 * este metodo debe leer el usuario desde el SecurityContext de Spring Security.
 */
public final class AuditContext {

    private AuditContext() {
    }

    public static String getCurrentUser() {
        return "SYSTEM";
    }
}
