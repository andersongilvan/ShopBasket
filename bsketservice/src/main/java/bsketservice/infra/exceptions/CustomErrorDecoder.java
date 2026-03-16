package bsketservice.infra.exceptions;

import feign.Response;

public class CustomErrorDecoder implements feign.codec.ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        switch (response.status()) {
            case 400:
                return new DataNotFoundException("Product not found");

            default:
                return new Exception("Failure to search for product.");
        }
    }
}
