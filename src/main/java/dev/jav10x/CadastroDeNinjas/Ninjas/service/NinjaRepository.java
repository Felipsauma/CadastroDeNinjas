package dev.jav10x.CadastroDeNinjas.Ninjas.service;
import dev.jav10x.CadastroDeNinjas.Ninjas.NinjaModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface NinjaRepository extends JpaRepository<NinjaModel, Long> {

}

