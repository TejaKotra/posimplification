package se.telenor.posimplification.service.impl;

import com.google.protobuf.ByteString;
import io.temporal.api.common.v1.Payload;
import io.temporal.api.common.v1.Payloads;
import io.temporal.common.converter.EncodingKeys;
import io.temporal.payload.codec.PayloadCodecException;
import jakarta.annotation.Nonnull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.service.TemporalCodecService;
import se.telenor.posimplification.util.TemporalCodecUtil;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.List;

@Profile({"!default","!local"})
@Component
public class TemporalCodecServiceImpl implements TemporalCodecService {

    static final ByteString METADATA_ENCODING = ByteString.copyFrom("binary/encrypted", StandardCharsets.UTF_8);

    private static final String CIPHER = "AES/GCM/NoPadding";

    static final String METADATA_ENCRYPTION_CIPHER_KEY = "encryption-cipher";
    static final ByteString METADATA_ENCRYPTION_CIPHER = ByteString.copyFrom(CIPHER, StandardCharsets.UTF_8);

    static final String METADATA_ENCRYPTION_KEY_ID_KEY = "encryption-key-id";

    private static final int GCM_NONCE_LENGTH_BYTE = 12;
    private static final int GCM_TAG_LENGTH_BIT = 128;
    private static final Charset UTF_8 = StandardCharsets.UTF_8;

    private final String encryptionKey;

    TemporalCodecServiceImpl(@Value("${temporal.payload.encryption.key}") String encryptionKey) {
        this.encryptionKey = encryptionKey;
    }

    @Nonnull
    @Override
    public List<Payload> encode(@Nonnull List<Payload> payloads) {
        return payloads.stream().map(this::encodePayload).toList();
    }

    private Payload encodePayload(Payload payload) {
        SecretKey key = getKey();

        byte[] encryptedData = encrypt(payload.toByteArray(), key);

        return Payload.newBuilder()
                .putMetadata(EncodingKeys.METADATA_ENCODING_KEY, METADATA_ENCODING)
                .putMetadata(METADATA_ENCRYPTION_CIPHER_KEY, METADATA_ENCRYPTION_CIPHER)
                .putMetadata(METADATA_ENCRYPTION_KEY_ID_KEY, ByteString.copyFromUtf8(encryptionKey))
                .setData(ByteString.copyFrom(encryptedData))
                .build();
    }

    private SecretKey getKey() {
        return new SecretKeySpec(encryptionKey.getBytes(UTF_8), "AES");
    }

    private byte[] encrypt(byte[] plainData, SecretKey key) {
        try {
            byte[] nonce = getNonce();
            Cipher cipher = Cipher.getInstance(CIPHER);
            cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(GCM_TAG_LENGTH_BIT, nonce));

            byte[] encryptedData = cipher.doFinal(plainData);

            return ByteBuffer.allocate(nonce.length + encryptedData.length)
                    .put(nonce)
                    .put(encryptedData)
                    .array();
        } catch (Exception e) {
            throw new PayloadCodecException(e);
        }
    }

    private static byte[] getNonce() {
        byte[] nonce = new byte[TemporalCodecServiceImpl.GCM_NONCE_LENGTH_BYTE];
        new SecureRandom().nextBytes(nonce);
        return nonce;
    }


    @Nonnull
    @Override
    public List<Payload> decode(@Nonnull List<Payload> payloads) {
        return payloads.stream().map(
                payload -> TemporalCodecUtil.decodePayload(payload, encryptionKey)).toList();
    }

    @Override
    public String decodedPayloads(String payloads) {
        Payloads decodedPayloads = Payloads.newBuilder()
                .addAllPayloads(decode(TemporalCodecUtil.mapFromJsonToProtobuf(payloads).getPayloadsList())).build();
        return TemporalCodecUtil.getDecodedPayload(decodedPayloads);
    }
}
