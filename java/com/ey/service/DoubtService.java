package com.ey.service;

import java.util.List;

import com.ey.dto.DoubtDto;

public interface DoubtService {

    DoubtDto create(DoubtDto dto);

    List<DoubtDto> getAll();

    DoubtDto getById(Long id);

    DoubtDto update(Long id, DoubtDto dto);

    void delete(Long id);
}

