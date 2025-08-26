package kr.co.example.gallery.block.repository;

import kr.co.example.gallery.block.entity.Block;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BlockRepository extends JpaRepository<Block, Integer> {
  Optional<Block> findByToken(String token);
}
