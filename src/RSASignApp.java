import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;

public class RSASignApp {

    public static void main(String[] args) throws Exception {

        String document1 = "Bonjour tout le monde";

        // Génération des clés
        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);

        KeyPair keyPair = generator.generateKeyPair();
        PublicKey publicKey = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();

        // ✍️ Signature (Émetteur)
        Signature signature =
                Signature.getInstance("SHA256withRSA");
        signature.initSign(privateKey);
        signature.update(document1.getBytes());

        byte[] docSign = signature.sign();

        // ✅ Vérification (Destinataire)
        String document2 = "Bonjour tout le monde";

        Signature signatureVerify =
                Signature.getInstance("SHA256withRSA");
        signatureVerify.initVerify(publicKey);
        signatureVerify.update(document2.getBytes());

        boolean result = signatureVerify.verify(docSign);

        System.out.println("Signature valide ? " + result);
    }
}
