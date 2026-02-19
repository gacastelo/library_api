package dev.gabriel.biblioteca_castelo.model.token;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "invalidatedToken")
public class InvalidatedToken {

    @Id
    String tokenId;

    private Date expiration;

    int usagesCount;

    public InvalidatedToken(String jti, Date expiration) {
        this.tokenId = jti;
        this.expiration = expiration;
    }

    public void increaseUsages(){
        this.usagesCount++;
    }
}
