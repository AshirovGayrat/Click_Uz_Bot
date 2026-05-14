package org.example.entity;

public class TalimEntity {

    private  String nomi ;

    private  String invoiceN;

    public TalimEntity(String nomi, String invoiceN) {
        this.nomi = nomi;
        this.invoiceN = invoiceN;
    }

    public String getNomi() {
        return nomi;
    }

    public void setNomi(String nomi) {
        this.nomi = nomi;
    }

    public String getInvoiceN() {
        return invoiceN;
    }

    public void setInvoiceN(String invoiceN) {
        this.invoiceN = invoiceN;
    }
}
