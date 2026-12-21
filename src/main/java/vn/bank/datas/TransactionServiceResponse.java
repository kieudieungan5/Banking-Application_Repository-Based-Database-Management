package vn.bank.datas;

import vn.bank.commons.TransactionStatus;

public class TransactionServiceResponse {
    private final TransactionStatus status;
    private final String message;
    private final String tranId;

    public TransactionServiceResponse(TransactionStatus status,
                                      String message,
                                      String tranId) {
        this.status = status;
        this.message = message;
        this.tranId = tranId;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getTranId() {
        return tranId;
    }
}
