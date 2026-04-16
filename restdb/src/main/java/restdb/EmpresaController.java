package restdb;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpresaController {
    @Autowired
    private EmpresaRepo empresasRepo;

    @GetMapping("/api/empresas")
    public Iterable<Empresa> getEmpresas() {
        Iterable<Empresa> empresas = empresasRepo.findAll();
        return empresas;
    }

    @PostMapping("/api/empresas")
    public Empresa createEmpresa(@RequestBody Empresa e){
        return empresasRepo.save(e);
    }

    @PutMapping("/api/empresas/{id}")
    public Empresa updateEmpresa(@PathVariable long id, @RequestBody Empresa e){
        Optional<Empresa> opt = empresasRepo.findById(id);
        if(opt.isEmpty()) return null;
        Empresa empresa = opt.get();
        empresa.setNome(e.getNome());
        empresa.setCnpj(e.getCnpj());
        empresa.setEmail(e.getEmail());
        return empresasRepo.save(empresa);
    }

    @DeleteMapping("/api/empresas/{id}")
    public void deleteEmpresa(@PathVariable long id){
        empresasRepo.deleteById(id);
    }
}