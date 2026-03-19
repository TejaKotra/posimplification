package se.telenor.posimplification.util;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.util.JsonFormat;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.temporal.api.common.v1.Payload;
import io.temporal.api.common.v1.Payloads;
import io.temporal.api.common.v1.Payloads.Builder;
import io.temporal.common.converter.EncodingKeys;
import io.temporal.payload.codec.PayloadCodecException;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

@Slf4j
@UtilityClass
@SuppressFBWarnings("EXS_EXCEPTION_SOFTENING_NO_CONSTRAINTS")
public class TemporalCodecUtil {

  public static final JsonFormat.Printer JSON_PRINTER = JsonFormat.printer();
  public static final String METADATA_ENCRYPTION_CIPHER_KEY = "encryption-cipher";
  public static final String METADATA_ENCRYPTION_KEY_ID_KEY = "encryption-key-id";
  public static final ByteString METADATA_ENCODING = ByteString.copyFrom("binary/encrypted", StandardCharsets.UTF_8);
  private static final SecureRandom secureRandom = new SecureRandom();
  private static final int GCM_TAG_LENGTH_BIT = 128;
  private static final int GCM_NONCE_LENGTH_BYTE = 12;
  private static final String CIPHER = "AES/GCM/NoPadding";
  public static final ByteString METADATA_ENCRYPTION_CIPHER = ByteString.copyFrom(CIPHER, StandardCharsets.UTF_8);
  private static final Charset UTF_8 = StandardCharsets.UTF_8;
  private static final JsonFormat.Parser JSON_FORMAT = JsonFormat.parser();

  public static Payload encodePayload(MessageLite payload, String encryptionKey) {
    SecretKey key = getKey(encryptionKey);

    byte[] encryptedData = encrypt(payload.toByteArray(), key);

    return Payload.newBuilder()
        .putMetadata(EncodingKeys.METADATA_ENCODING_KEY, METADATA_ENCODING)
        .putMetadata(METADATA_ENCRYPTION_CIPHER_KEY, METADATA_ENCRYPTION_CIPHER)
        .putMetadata(METADATA_ENCRYPTION_KEY_ID_KEY, ByteString.copyFromUtf8(encryptionKey))
        .setData(ByteString.copyFrom(encryptedData))
        .build();
  }

  public static Payload decodePayload(Payload payload, String encryptionKey) {
    if (METADATA_ENCODING.equals(
        payload.getMetadataOrDefault(EncodingKeys.METADATA_ENCODING_KEY, null))) {
      SecretKey key = getKey(encryptionKey);

      byte[] plainData;
      try {
        plainData = decrypt(payload.getData().toByteArray(), key);
        return Payload.parseFrom(plainData);
      } catch (Exception e) {
        throw new PayloadCodecException(e);
      }
    } else {
      return payload;
    }
  }

  private SecretKey getKey(String encryptionKey) {
    return new SecretKeySpec(encryptionKey.getBytes(UTF_8), "AES");
  }

  private static byte[] getNonce(int size) {
    byte[] nonce = new byte[size];
    secureRandom.nextBytes(nonce);
    return nonce;
  }

  private byte[] encrypt(byte[] plainData, SecretKey key) {
    try {
      byte[] nonce = getNonce(GCM_NONCE_LENGTH_BYTE);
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

  private byte[] decrypt(byte[] encryptedDataWithNonce, SecretKey key) {
    try {
      ByteBuffer buffer = ByteBuffer.wrap(encryptedDataWithNonce);

      byte[] nonce = new byte[GCM_NONCE_LENGTH_BYTE];
      buffer.get(nonce);
      byte[] encryptedData = new byte[buffer.remaining()];
      buffer.get(encryptedData);

      Cipher cipher = Cipher.getInstance(CIPHER);

      cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(GCM_TAG_LENGTH_BIT, nonce));

      return cipher.doFinal(encryptedData);
    } catch (Exception e) {
      throw new PayloadCodecException(e);
    }
  }

  public static Payloads mapFromJsonToProtobuf(String payloads) {
    try {
      Builder incomingPayloads = Payloads.newBuilder();
      JSON_FORMAT.merge(payloads, incomingPayloads);
      return incomingPayloads.build();
    } catch (InvalidProtocolBufferException ex) {
      throw new PayloadCodecException(ex);
    }
  }

  public static String getDecodedPayload(Payloads payloads) {
    try {
      return JSON_PRINTER.print(payloads);
    } catch (InvalidProtocolBufferException ex) {
      throw new PayloadCodecException(ex);
    }
  }

}
