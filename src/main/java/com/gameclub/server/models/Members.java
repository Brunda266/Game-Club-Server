package com.gameclub.server.models;

@Document (collection = "members")
public class Members {
    private String id;
    private String name;
    private String phoneno;
    private Long balance;
    public String getId() {
        return mem_id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhoneno() {
        return phoneno;
    }
    public void setPhoneno(String phoneno) {
        this.phoneno = phoneno;
    }
    public Long getBalance() {
        return balance;
    }
    public void setBalance(Long balance) {
        this.balance = balance;
    }

}
