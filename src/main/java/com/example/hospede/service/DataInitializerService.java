package com.example.hospede.service;



import com.example.hospede.model.*;
import com.example.hospede.repository.AdminRepository;
import com.example.hospede.repository.HotelRepository;
import com.example.hospede.repository.QuartoRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class DataInitializerService {

    private final AdminRepository adminRepository;
    private final HotelRepository hotelRepository;
    private final QuartoRepository quartoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializerService(AdminRepository adminRepository, HotelRepository hotelRepository, QuartoRepository quartoRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.hotelRepository = hotelRepository;
        this.quartoRepository = quartoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        if (adminRepository.count() == 0) {
            Admin admin = new Admin();
            admin.setNome("Admin Master");
            admin.setEmail("admin@gmail.com");
            admin.setSenha(passwordEncoder.encode("admin2025"));
            adminRepository.save(admin);
        }

        if (hotelRepository.count() == 0) {
            Hotel hotel = new Hotel();
            hotel.setNome("Hotel Paraíso das Águas");
            hotel.setCidade("Caldas Novas");
            hotel.setEndereco("Av. Principal, 123");
            hotel.setImagemUrl("https://scjmnsuidsjcnerccxhe.supabase.co/storage/v1/object/public/images/public/2syptnorb2.png" );
            Hotel hotelSalvo = hotelRepository.save(hotel);

            Quarto q1 = new Quarto();
            q1.setHotel(hotelSalvo);
            q1.setNumero("101");
            q1.setTipo(TipoQuarto.CASAL);
            q1.setPrecoPorNoite(new BigDecimal("280.00"));
            q1.setDisponivel(true);

            quartoRepository.save(q1);
        }
    }
}