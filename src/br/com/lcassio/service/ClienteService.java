package br.com.lcassio.service;

import br.com.lcassio.dao.ClienteDao;
import br.com.lcassio.dao.ClienteDaoMock;
import br.com.lcassio.dao.IClienteDao;


public class ClienteService {

    private IClienteDao clienteDao;

    public ClienteService(IClienteDao clienteDao) {
        //clienteDao = new ClienteDao();
        //clienteDao = new ClienteDaoMock();
        this.clienteDao = clienteDao;
    }

    public String salvar() {
        clienteDao.salvar();
        return "Sucesso";
    }
}
