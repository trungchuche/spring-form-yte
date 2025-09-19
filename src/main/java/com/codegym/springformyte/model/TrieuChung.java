package com.codegym.springformyte.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class TrieuChung {
    private Boolean sot;
    private Boolean ho;
    private Boolean khoTho;
    private Boolean dauHong;
    private Boolean non;
    private Boolean tieuChay;
    private Boolean xuatHuyetNgoaiDa;
    private Boolean noiBanNgoaiDa;
}
