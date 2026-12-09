package com.inttegro;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.inttegro.files.UploadRequestStatus;
import com.inttegro.otp.InitiateParams;
import com.inttegro.otp.AlphabetType;
import com.inttegro.otp.Purpose;
import com.inttegro.otp.TransmissionStatus;
import com.inttegro.otp.Verification;
import com.inttegro.otp.VerificationVerdict;
import com.inttegro.products.Type;
import com.inttegro.refunds.FailureReason;
import com.inttegro.refunds.Reason;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DomainEnumsTest {
    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void serializesDomainEnumsToTheirWireValues() throws Exception {
        assertEquals("\"digital\"", mapper.writeValueAsString(Type.DIGITAL));
        assertEquals("\"requested_by_customer\"", mapper.writeValueAsString(Reason.REQUESTED_BY_CUSTOMER));
        assertEquals("\"refund_declined\"", mapper.writeValueAsString(FailureReason.REFUND_DECLINED));
        assertEquals("\"pending\"", mapper.writeValueAsString(UploadRequestStatus.PENDING));
    }

    @Test
    void deserializesWireValuesToDomainEnums() throws Exception {
        assertEquals(Type.DIGITAL, mapper.readValue("\"digital\"", Type.class));
        assertEquals(Reason.REQUESTED_BY_CUSTOMER, mapper.readValue("\"requested_by_customer\"", Reason.class));
        assertEquals(FailureReason.UNKNOWN, mapper.readValue("\"unknown\"", FailureReason.class));
        assertEquals(UploadRequestStatus.PENDING, mapper.readValue("\"pending\"", UploadRequestStatus.class));
    }

    @Test
    void otpRequestsAndNestedResponsesRemainStronglyTyped() throws Exception {
        var request = InitiateParams.builder()
                .recipient("+233241234567")
                .purpose(Purpose.SIGN_IN)
                .serviceName("Inttegro")
                .tokenAlphabetType(AlphabetType.NUMERIC)
                .tokenSize(6)
                .build();
        assertEquals("numeric", mapper.valueToTree(request).get("token_alphabet_type").asText());
        assertEquals("sign_in", mapper.valueToTree(request).get("purpose").asText());

        var verification = mapper.readValue(
                "{\"transaction\":{\"id\":\"ot_test\",\"status\":\"pending_verification\",\"transmission\":{\"status\":\"submitted\"}},\"verification_attempt\":{\"id\":\"ov_test\",\"result\":{\"verdict\":\"pass\"}}}",
                Verification.class);
        assertEquals(TransmissionStatus.SUBMITTED, verification.transaction.transmission.status);
        assertEquals(VerificationVerdict.PASS, verification.verificationAttempt.result.verdict);
    }
}
