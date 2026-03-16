package bsketservice.http.requests;

import bsketservice.infra.enums.PaymentMethod;

public record PaymentRequest(PaymentMethod paymentMethod) {
}
