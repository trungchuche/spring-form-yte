package com.codegym.springformyte.service;

import com.codegym.springformyte.model.FormYTe;

import java.util.List;

public interface IFormYTeService <F>{
    List<F> findAll();

    F findById(Integer id);

    void save(FormYTe formYTe);

    void update(Integer id, FormYTe formYTe);
}
