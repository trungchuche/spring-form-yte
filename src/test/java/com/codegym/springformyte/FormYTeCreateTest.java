package com.codegym.springformyte;

import com.codegym.springformyte.model.FormYTe;
import com.codegym.springformyte.model.TrieuChung;
import com.codegym.springformyte.model.LichSuTiepXuc;
import com.codegym.springformyte.service.FormYTeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FormYTeCreateTest {
    @Test
    public void testCreateFormYTeFullFields() {
        FormYTe form = new FormYTe();
        form.setHoTen("Nguyen Van B");
        form.setNamSinh(1995);
        form.setGioiTinh(true);
        form.setQuocTich("Viet Nam");
        form.setCccd("987654321");
        form.setPhuongTien("Tàu bay");
        form.setSoHieuPhuongTien("VN123");
        form.setSoGhe(15);
        form.setNgayKhoiHanh(10);
        form.setThangKhoiHanh(9);
        form.setNamKhoiHanh(2025);
        form.setNgayKetThuc(12);
        form.setThangKetThuc(9);
        form.setNamKetThuc(2025);
        form.setLichSuDiChuyen("Hà Nội, TP.HCM");
        form.setTinhThanh("Hà Nội");
        form.setQuanHuyen("Ba Đình");
        form.setPhuongXa("Phường 2");
        form.setDiaChi("Số 2, Đường B");
        form.setDienThoai("0987654321");
        form.setEmail("b@example.com");

        TrieuChung tc = TrieuChung.builder()
                .sot(true)
                .ho(true)
                .khoTho(false)
                .dauHong(true)
                .non(false)
                .xuatHuyetNgoaiDa(false)
                .noiBanNgoaiDa(true)
                .build();
        form.setTrieuChung(tc);

        LichSuTiepXuc ls = LichSuTiepXuc.builder()
                .tiepXucVoiDongVat(false)
                .tiepXucVoiNguoiBenh(true)
                .build();
        form.setLichSuTiepXuc(ls);

        // Assertions for all fields
        Assertions.assertEquals("Nguyen Van B", form.getHoTen());
        Assertions.assertEquals(1995, form.getNamSinh());
        Assertions.assertTrue(form.getGioiTinh());
        Assertions.assertEquals("Viet Nam", form.getQuocTich());
        Assertions.assertEquals("987654321", form.getCccd());
        Assertions.assertEquals("Tàu bay", form.getPhuongTien());
        Assertions.assertEquals("VN123", form.getSoHieuPhuongTien());
        Assertions.assertEquals(15, form.getSoGhe());
        Assertions.assertEquals(10, form.getNgayKhoiHanh());
        Assertions.assertEquals(9, form.getThangKhoiHanh());
        Assertions.assertEquals(2025, form.getNamKhoiHanh());
        Assertions.assertEquals(12, form.getNgayKetThuc());
        Assertions.assertEquals(9, form.getThangKetThuc());
        Assertions.assertEquals(2025, form.getNamKetThuc());
        Assertions.assertEquals("Hà Nội, TP.HCM", form.getLichSuDiChuyen());
        Assertions.assertEquals("Hà Nội", form.getTinhThanh());
        Assertions.assertEquals("Ba Đình", form.getQuanHuyen());
        Assertions.assertEquals("Phường 2", form.getPhuongXa());
        Assertions.assertEquals("Số 2, Đường B", form.getDiaChi());
        Assertions.assertEquals("0987654321", form.getDienThoai());
        Assertions.assertEquals("b@example.com", form.getEmail());

        // Triệu chứng
        Assertions.assertTrue(form.getTrieuChung().getSot());
        Assertions.assertTrue(form.getTrieuChung().getHo());
        Assertions.assertFalse(form.getTrieuChung().getKhoTho());
        Assertions.assertTrue(form.getTrieuChung().getDauHong());
        Assertions.assertFalse(form.getTrieuChung().getNon());
        Assertions.assertFalse(form.getTrieuChung().getXuatHuyetNgoaiDa());
        Assertions.assertTrue(form.getTrieuChung().getNoiBanNgoaiDa());

        // Lịch sử tiếp xúc
        Assertions.assertFalse(form.getLichSuTiepXuc().getTiepXucVoiDongVat());
        Assertions.assertTrue(form.getLichSuTiepXuc().getTiepXucVoiNguoiBenh());
    }

    @Test
    public void testSaveFormYTe() {
        FormYTeService service = new FormYTeService();
        FormYTe form = new FormYTe();
        form.setId(100);
        form.setHoTen("Test Save");
        service.save(form);
        FormYTe result = (FormYTe) service.findById(100);
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Test Save", result.getHoTen());
    }
}
