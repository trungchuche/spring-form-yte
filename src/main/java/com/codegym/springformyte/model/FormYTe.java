package com.codegym.springformyte.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class FormYTe {
    private Integer id;
    private String hoTen;
    private Integer namSinh;
    private Boolean gioiTinh;
    private String quocTich;
    private String cccd;
    private String phuongTien;
    private String soHieuPhuongTien;
    private Integer ngayKhoiHanh;
    private Integer thangKhoiHanh;
    private Integer namKhoiHanh;
    private Integer ngayKetThuc;
    private Integer thangKetThuc;
    private Integer namKetThuc;
    private String lichSuDiChuyen;
    private String tinhThanh;
    private String quanHuyen;
    private String diaChi;
    private String dienThoai;
    private String email;
    private TrieuChung trieuChung;
    private LichSuTiepXuc lichSuTiepXuc;
    private String phuongXa;
    private Integer soGhe;

}
