package com.example.gimnasio.repo;

import com.example.gimnasio.model.Cliente;
import com.example.gimnasio.model.ClaseGimnasio;
import com.example.gimnasio.model.Turno;
import com.google.gson.reflect.TypeToken;
import java.util.List;

public class DataStoreSingleton {

    private static DataStoreSingleton instancia;

    private JsonRepository<Cliente> clientesRepo;
    private JsonRepository<ClaseGimnasio> clasesRepo;
    private JsonRepository<Turno> turnosRepo;

    private DataStoreSingleton() {
        clientesRepo = new JsonRepository<>(
                "clientes.json",
                new TypeToken<List<Cliente>>(){}.getType()
        );

        clasesRepo = new JsonRepository<>(
                "clases.json",
                new TypeToken<List<ClaseGimnasio>>(){}.getType()
        );

        turnosRepo = new JsonRepository<>(
                "turnos.json",
                new TypeToken<List<Turno>>(){}.getType()
        );
    }

    public static DataStoreSingleton getInstancia() {
        if (instancia == null) {
            instancia = new DataStoreSingleton();
        }
        return instancia;
    }

    public JsonRepository<Cliente> getClientesRepo() { return clientesRepo; }
    public JsonRepository<ClaseGimnasio> getClasesRepo() { return clasesRepo; }
    public JsonRepository<Turno> getTurnosRepo() { return turnosRepo; }
}
