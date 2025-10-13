package com.paleteria.pos.service;

import com.paleteria.pos.dao.ReporteDao;
import java.time.LocalDate;
import java.util.List;

public class ReporteService {
    private final ReporteDao dao = new ReporteDao();

    public ReporteDao.CorteDia corteHoy() throws Exception {
        return dao.corteDia(LocalDate.now());
    }

    public List<ReporteDao.Linea> detalleHoy() throws Exception {
        return dao.detalleDia(LocalDate.now());
    }
}
