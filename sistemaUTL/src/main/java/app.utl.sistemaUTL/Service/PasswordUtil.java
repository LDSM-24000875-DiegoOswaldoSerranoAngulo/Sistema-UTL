package app.utl.sistemaUTL.Service;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Cifra y verifica contraseñas usando solo lo que ya trae Java (sin librerías extra).
 *
 * Usa PBKDF2 con HMAC-SHA256, una "sal" distinta para cada contraseña y muchas
 * repeticiones, para que aunque se filtre la base de datos no se pueda sacar
 * la contraseña original. Lo que se guarda en la columna `contrasenia` es:
 *
 *   pbkdf2_sha256$repeticiones$sal$hash
 *
 * (cabe de sobra en el VARCHAR(255) de la tabla).
 */
public class PasswordUtil {
    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int REPETICIONES = 600_000;
    private static final int BYTES_SAL = 16;
    private static final int BITS_HASH = 256;

    private PasswordUtil() {}

    /** Convierte una contraseña en texto plano en su versión cifrada para guardar en MySQL. */
    public static String cifrar(String contrasenia) {
        try {
            byte[] sal = new byte[BYTES_SAL];
            new SecureRandom().nextBytes(sal);
            byte[] hash = derivar(contrasenia.toCharArray(), sal, REPETICIONES);
            return "pbkdf2_sha256$" + REPETICIONES + "$"
                    + Base64.getEncoder().encodeToString(sal) + "$"
                    + Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new IllegalStateException("No se pudo cifrar la contraseña.", e);
        }
    }

    /** Revisa si una contraseña en texto plano coincide con la versión cifrada guardada. */
    public static boolean verificar(String contrasenia, String guardada) {
        try {
            String[] partes = guardada.split("\\$");
            if (partes.length != 4 || !partes[0].equals("pbkdf2_sha256")) return false;
            int repeticiones = Integer.parseInt(partes[1]);
            byte[] sal = Base64.getDecoder().decode(partes[2]);
            byte[] esperado = Base64.getDecoder().decode(partes[3]);
            byte[] calculado = derivar(contrasenia.toCharArray(), sal, repeticiones);
            // isEqual compara en tiempo constante (evita pistas por cuánto tarda la comparación)
            return MessageDigest.isEqual(esperado, calculado);
        } catch (Exception e) {
            return false;
        }
    }

    private static byte[] derivar(char[] contrasenia, byte[] sal, int repeticiones) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(contrasenia, sal, repeticiones, BITS_HASH);
        try {
            return SecretKeyFactory.getInstance(ALGORITMO).generateSecret(spec).getEncoded();
        } finally {
            spec.clearPassword(); // borra la contraseña de la memoria
        }
    }
}